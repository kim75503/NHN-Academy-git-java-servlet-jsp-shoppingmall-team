package com.nhnacademy.shoppingmall.controller.cart;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.io.IOException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService;

    @GetMapping("/view.do")
    public String view(HttpSession session, Model model) {
        Cart cart = getOrCreateCart(session);

        model.addAttribute("cartItems", cart.getCartItems());
        model.addAttribute("totalPrice", cart.getTotalPrice());

        return "shop/cart/view";
    }

    @PostMapping("/add.do")
    public String add(HttpSession session,
                @RequestParam("product_id") int productId,
                      @RequestParam("quantity") int quantity) {


        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        if (cart.exists(productId)) {
            CartItem item = cart.getItem(productId);
            if (item != null) {
                cart.updateQuantity(productId, item.getQuantity() + quantity);
            }
        } else {
            Product product = productService.getProduct(productId);
            cart.addItem(new CartItem(productId, product.getProductName(), product.getProductPrice(), quantity));
        }

        return "redirect:/cart/view.do";
    }

    @GetMapping("/clear.do")
    public String clear(HttpSession session){
        if(session != null) {
            Cart cart = (Cart)session.getAttribute("cart");

            if(cart != null) {
                cart.clear();
            }
        }
        return "redirect:/cart/view.do";
    }

    @GetMapping("/delete.do")
    public String delete(HttpSession session,
            @RequestParam("product_id") int productId) {

            if (session != null) {
                Cart cart = (Cart) session.getAttribute("cart");

                if (cart != null) {
                    cart.removeItem(productId);
                }
            }

        return "redirect:/cart/view.do";
    }

    @GetMapping("/update.do")
    public String update(HttpSession session,
                         @RequestParam("product_id") int productId,
                         @RequestParam("action") String action) throws ServletException, IOException {


        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null && cart.exists(productId)) {
            CartItem item = cart.getItem(productId);

            if ("increase".equals(action)) {
                cart.updateQuantity(productId, item.getQuantity() + 1);
            } else if ("decrease".equals(action)) {
                if (item.getQuantity() > 1) {
                    cart.updateQuantity(productId, item.getQuantity() - 1);
                } else {
                    cart.removeItem(productId);
                }
            }
        }

        return "redirect:/cart/view.do";
    }

      
    @GetMapping("/view.do")
    public String view(HttpSession session, Model model) throws ServletException, IOException {

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        model.addAttribute("cartItems", cart.getCartItems());
        model.addAttribute("totalPrice", cart.getTotalPrice());

        return "shop/cart/view";
    }
}