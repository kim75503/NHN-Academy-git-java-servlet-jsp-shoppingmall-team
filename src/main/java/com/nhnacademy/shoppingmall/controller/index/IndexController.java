package com.nhnacademy.shoppingmall.controller.index;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController{
    @GetMapping({"/", "index.do"})
    public String welcome() {
        return "redirect:/product/list.do";
    }
}