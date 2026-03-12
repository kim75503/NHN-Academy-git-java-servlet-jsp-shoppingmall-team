package com.nhnacademy.shoppingmall.controller.cart;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

@RequestMapping(method = Method.GET, value = "/cart/update.do")
public class CartUpdateController implements BaseController {

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
}