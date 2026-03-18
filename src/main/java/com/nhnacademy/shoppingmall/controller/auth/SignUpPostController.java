//package com.nhnacademy.shoppingmall.controller.auth;
//
//import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
//import com.nhnacademy.shoppingmall.common.event.SignUpSuccessEvent;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
//import com.nhnacademy.shoppingmall.point.listener.UserPointRewardListener;
//import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
//import com.nhnacademy.shoppingmall.point.service.impl.PointServiceImpl;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.time.LocalDateTime;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequestMapping(method = RequestMapping.Method.POST, value = "/signupAction.do")
//public class SignUpPostController implements BaseController {
//
//    private final UserService userService;
//
//    public SignUpPostController() {
//        UserEventPublisher userEventPublisher = new UserEventPublisher();
//
//        userEventPublisher.addListener(new UserPointRewardListener(
//                new PointServiceImpl(new PointHistoryRepositoryImpl(), new UserRepositoryImpl())));
//
//        this.userService = new UserServiceImpl(new UserRepositoryImpl(), userEventPublisher);
//    }
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("user_id");
//        String userName = req.getParameter("user_name");
//        String userPassword = req.getParameter("user_password");
//        String userBirth = req.getParameter("user_birth");
//
//        if (userId == null || userName == null || userPassword == null || userBirth == null) {
//            return "redirect:/signup.do";
//        }
//
//        try {
//            User newUser = new User(userId, userName, userPassword, userBirth,
//                    User.Auth.ROLE_USER, 0, LocalDateTime.now(), null);
//
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//            userService.saveUser(newUser, requestChannel);
//
//            log.info("회원가입 성공 및 이벤트 발행 완료: {}", userId);
//            return "redirect:/login.do";
//
//        } catch (Exception e) {
//            log.error("회원가입 실패: {}", e.getMessage());
//            return "redirect:/signup.do";
//        }
//    }
//}