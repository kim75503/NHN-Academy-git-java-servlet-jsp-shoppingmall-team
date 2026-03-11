package com.nhnacademy.shoppingmall.controller.pointHistory;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.point.service.PointService;
import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@RequestMapping(method = Method.GET , value = "/mypage/point-history.do")
public class PointHistoryController implements BaseController {
    private final PointService pointService = new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl());
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        User user = (User) req.getSession().getAttribute("user");

        int page = 1;
        int pageSize = 10;
        String pageStr = req.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        Page<PointHistory> pointPage = pointService.getPointHistories(user.getUserId(), page, pageSize);

        req.setAttribute("histories", pointPage.getContent());
        req.setAttribute("totalCount", pointPage.getTotalCount());
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPage", (int) Math.ceil((double) pointPage.getTotalCount() / pageSize));

        return "shop/mypage/point_history";
    }
}
