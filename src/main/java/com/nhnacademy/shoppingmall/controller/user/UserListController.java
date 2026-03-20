//package com.nhnacademy.shoppingmall.controller.user;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.page.Page;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/user/list.do")
//public class UserListController implements BaseController {
//    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        int page = 1;
//        int pageSize = 10;
//
//        String pageStr = req.getParameter("page");
//        if (pageStr != null) {
//            page = Integer.parseInt(pageStr);
//        }
//
//        Page<User> userPage = userService.getAllUsers(page, pageSize);
//
//        req.setAttribute("userList", userPage.getContent());
//        req.setAttribute("totalCount", userPage.getTotalCount());
//        req.setAttribute("currentPage", page);
//        req.setAttribute("totalPage", (int) Math.ceil((double) userPage.getTotalCount() / pageSize));
//
//        return "/admin/user/user_list";
//    }
//}