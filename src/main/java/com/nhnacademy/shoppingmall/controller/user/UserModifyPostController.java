//package com.nhnacademy.shoppingmall.controller.user;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@RequestMapping(method = Method.POST, value = "/mypage/user-modifyAction.do")
//public class UserModifyPostController implements BaseController {
//    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        User currentUser = (User) req.getSession().getAttribute("user");
//
//        String name = req.getParameter("user_name");
//        String birth = req.getParameter("user_birth");
//        String pass = req.getParameter("user_password");
//
//        User updatedUser = new User(
//            currentUser.getUserId(),
//            name,
//            (pass == null || pass.isEmpty()) ? currentUser.getUserPassword() : pass,
//            birth,
//            currentUser.getUserAuth(),
//            currentUser.getUserPoint(),
//            currentUser.getCreatedAt(),
//            currentUser.getLatestLoginAt()
//        );
//
//        userService.updateUser(updatedUser);
//
//        req.getSession().setAttribute("user", updatedUser);
//
//        return "redirect:/mypage/index.do";
//    }
//}