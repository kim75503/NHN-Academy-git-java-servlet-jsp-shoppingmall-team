package com.nhnacademy.shoppingmall.common.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LayoutInterceptor implements HandlerInterceptor {

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, 
                            Object handler, ModelAndView modelAndView) throws Exception {

        if (modelAndView == null) return;

        String viewName = modelAndView.getViewName();

        if (viewName == null
                || viewName.startsWith("redirect:")
                || viewName.startsWith("forward:")
                || viewName.startsWith("layout/")) {
            return;
        }

        String layout;

        if (viewName.contains("admin/")) {
            layout = "layout/admin";
        } else if (viewName.contains("mypage/")) {
            layout = "layout/mypage";
        } else {
            layout = "layout/shop";
        }
        
        modelAndView.addObject("layout_content_holder", "/WEB-INF/views/" + viewName + ".jsp");
        modelAndView.setViewName(layout);
    }
}