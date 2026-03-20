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
//@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/user/update.do")
//public class AdminUserUpdateController implements BaseController {
//    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("user_id");
//        String name = req.getParameter("user_name");
//        String birth = req.getParameter("user_birth");
//        int point = Integer.parseInt(req.getParameter("user_point"));
//        User.Auth auth = User.Auth.valueOf(req.getParameter("user_auth"));
//
//        User user = userService.getUser(userId);
//        User updatedUser = new User(
//                user.getUserId(), name, user.getUserPassword(), birth,
//                auth, point, user.getCreatedAt(), user.getLatestLoginAt()
//        );
//
//        userService.updateUser(updatedUser);
//
//        return "redirect:/admin/user/list.do";
//    }
//}