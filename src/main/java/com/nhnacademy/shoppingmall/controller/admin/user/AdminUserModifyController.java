//package com.nhnacademy.shoppingmall.controller.admin.user;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/user/modify.do")
//public class AdminUserModifyController implements BaseController {
//    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("user_id");
//        User user = userService.getUser(userId);
//
//        req.setAttribute("targetUser", user);
//        return "/admin/user/user_modify";
//    }
//}