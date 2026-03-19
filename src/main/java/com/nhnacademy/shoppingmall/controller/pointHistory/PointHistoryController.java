package com.nhnacademy.shoppingmall.controller.pointHistory;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RequestMapping("/mypage")
@RequiredArgsConstructor
@Controller
public class PointHistoryController{
    private final PointService pointService;

    @GetMapping("/point-history.do")
    public String execute(Model model, HttpSession session, @RequestParam(name = "page", defaultValue = "1") int page) {
        User user = (User) session.getAttribute("user");

        int pageSize = 10;

        Page<PointHistory> pointPage = pointService.getPointHistories(user.getUserId(), page, pageSize);

        model.addAttribute("histories", pointPage.getContent());
        model.addAttribute("totalCount", pointPage.getTotalCount());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", (int) Math.ceil((double) pointPage.getTotalCount() / pageSize));

        return "shop/mypage/point_history";
    }
}
