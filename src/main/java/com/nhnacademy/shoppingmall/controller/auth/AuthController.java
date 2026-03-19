package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.cart.service.CartService;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Slf4j
@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final CartService cartService;
    private final RequestChannel requestChannel;

    @GetMapping("/login.do")
    public String loginForm(HttpSession session) {
        if (session != null && session.getAttribute("user") != null) {
            return "redirect:/index.do";
        }
        return "shop/login/login_form";
    }

    @PostMapping("/loginAction.do")
    public String loginAction(@RequestParam("user_id") String userId,
                              @RequestParam("user_password") String userPassword,
                              HttpSession session,
                              Model model) {
        try {
            Cart guestCart = (Cart) session.getAttribute("cart");
            User user = userService.doLogin(userId, userPassword, guestCart, requestChannel);

            session.setAttribute("user", user);
            session.setMaxInactiveInterval(60 * 60);

            Cart dbCart = cartService.getCartByUserId(user.getUserId());
            if (guestCart != null) {
                for (CartItem guestItem : guestCart.getCartItems()) {
                    if (dbCart.exists(guestItem.getProductId())) {
                        CartItem dbItem = dbCart.getItem(guestItem.getProductId());
                        dbCart.updateQuantity(guestItem.getProductId(), dbItem.getQuantity() + guestItem.getQuantity());
                    } else {
                        dbCart.addItem(guestItem);
                    }
                }
            }
            session.setAttribute("cart", dbCart);
            return "redirect:/index.do";

        } catch (UserNotFoundException e) {
            model.addAttribute("loginFail", true);
            model.addAttribute("errorMessage", e.getMessage());
            return "shop/login/login_form";
        }
    }

    @PostMapping("/logoutAction.do")
    public String logout(HttpSession session) {
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user != null) {
            userService.doLogout(user, cart, requestChannel);
            session.invalidate();
            log.info("사용자 로그아웃 완료: {}", user.getUserId());
        }

        return "redirect:/index.do";
    }

    @GetMapping("/signup.do")
    public String signUpForm() {
        return "shop/signup/signup_form";
    }

    @PostMapping("/signupAction.do")
    public String signUpAction(@RequestParam("user_id") String userId,
                               @RequestParam("user_name") String userName,
                               @RequestParam("user_password") String userPassword,
                               @RequestParam("user_birth") String userBirth) {
        try {
            User newUser = new User(userId, userName, userPassword, userBirth,
                    User.Auth.ROLE_USER, 0, LocalDateTime.now(), null);

            userService.saveUser(newUser, requestChannel);

            log.info("회원가입 성공: {}", userId);
            return "redirect:/login.do";

        } catch (Exception e) {
            log.error("회원가입 실패: {}", e.getMessage());
            return "redirect:/signup.do";
        }
    }
}