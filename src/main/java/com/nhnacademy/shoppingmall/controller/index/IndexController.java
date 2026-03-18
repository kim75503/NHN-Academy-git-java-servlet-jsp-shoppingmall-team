package com.nhnacademy.shoppingmall.controller.index;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class IndexController   {
    @GetMapping("/index.do")
    public String index(HttpServletRequest req, HttpServletResponse resp) {
        return "redirect:/product/list.do";
    }
}