package com.nhnacademy.shoppingmall.controller.user;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mypage")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/user-modify.do")
    public String modifyForm() {
        return "shop/mypage/user_modify";
    }

    @PostMapping("/user-modifyAction.do")
    public String modifyAction(HttpSession session,
                               @RequestParam("user_name") String name,
                               @RequestParam("user_birth") String birth,
                               @RequestParam(name = "user_password", required = false) String pass) {

        User currentUser = (User) session.getAttribute("user");

        User updatedUser = new User(
                currentUser.getUserId(),
                name,
                (pass == null || pass.isEmpty()) ? currentUser.getUserPassword() : pass,
                birth,
                currentUser.getUserAuth(),
                currentUser.getUserPoint(),
                currentUser.getCreatedAt(),
                currentUser.getLatestLoginAt()
        );

        userService.updateUser(updatedUser);
        session.setAttribute("user", updatedUser);

        return "redirect:/mypage/index.do";
    }
}