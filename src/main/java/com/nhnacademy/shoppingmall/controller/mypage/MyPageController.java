package com.nhnacademy.shoppingmall.controller.mypage;

import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyPageController{

    @GetMapping("/mypage.do")
    public String mypageVieww(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.do";
        }
        
        return "shop/mypage/index";
    }
}