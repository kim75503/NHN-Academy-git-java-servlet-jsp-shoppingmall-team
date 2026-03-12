package com.nhnacademy.shoppingmall.controller.cart;

import com.nhnacademy.shoppingmall.cart.domain.Cart;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@RequestMapping(method = RequestMapping.Method.GET, value = "/cart/delete.do")
public class CartDeleteItemController implements BaseController {

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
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
}