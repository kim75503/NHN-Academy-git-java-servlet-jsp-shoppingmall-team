package com.nhnacademy.shoppingmall.controller.cart;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.product.domain.Product;
import com.nhnacademy.shoppingmall.product.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final ProductService productService ;

    @PostMapping("/add.do")
    public String add(HttpServletRequest req, HttpServletResponse resp) {
        int productId = Integer.parseInt(req.getParameter("product_id"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        if (cart.exists(productId)) {
            CartItem item = cart.getItem(productId);

            if(item != null) {
                int newQuantity = item.getQuantity() + quantity;
                cart.updateQuantity(productId, newQuantity);
            }
        } else {
            Product product = productService.getProduct(productId);
            cart.addItem(new CartItem(productId, product.getProductName(), product.getProductPrice(), quantity));
        }

        return "redirect:/cart/view.do";
    }

    @GetMapping("/clear.do")
    public String clear(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        if(session != null) {
            Cart cart = (Cart)session.getAttribute("cart");

            if(cart != null) {
                cart.clear();
            }
        }
        return "redirect:/cart/view.do";
    }

    @GetMapping("/delete.do")
    public String delete(HttpServletRequest req, HttpServletResponse resp) {
        String productIdStr = req.getParameter("product_id");

        if (productIdStr != null) {
            int productId = Integer.parseInt(productIdStr);

            HttpSession session = req.getSession(false);
            if (session != null) {
                Cart cart = (Cart) session.getAttribute("cart");

                if (cart != null) {
                    cart.removeItem(productId);
                }
            }
        }

        return "redirect:/cart/view.do";
    }

    @GetMapping("/cart/update.do")
    public String update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productIdStr = req.getParameter("product_id");
        String action = req.getParameter("action");

        if (productIdStr == null || action == null) {
            return "redirect:/cart/view.do";
        }

        int productId = Integer.parseInt(productIdStr);

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null && cart.exists(productId)) {
            CartItem item = cart.getItem(productId);

            if ("increase".equals(action)) {
                cart.updateQuantity(productId, item.getQuantity() + 1);
            }
            else if ("decrease".equals(action)) {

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
    public String view(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if(cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        req.setAttribute("cartItems", cart.getCartItems());
        req.setAttribute("totalPrice", cart.getTotalPrice());

        return "shop/cart/view";
    }
}