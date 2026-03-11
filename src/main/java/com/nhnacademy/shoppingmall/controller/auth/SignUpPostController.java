package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = RequestMapping.Method.POST, value = "/signupAction.do")
public class SignUpPostController implements BaseController {

    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String userId = req.getParameter("user_id");
        String userName = req.getParameter("user_name");
        String userPassword = req.getParameter("user_password");
        String userBirth = req.getParameter("user_birth");

        if (userId == null || userName == null || userPassword == null || userBirth == null) {
            return "redirect:/signup.do";
        }

        try {
            User newUser = new User(
                userId, 
                userName, 
                userPassword, 
                userBirth, 
                User.Auth.ROLE_USER,
                0,
                LocalDateTime.now(), 
                null
            );

            userService.saveUser(newUser);
            log.info("New user registered: {}", userId);

            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");

            if(requestChannel != null) {
                PointChannelRequest pointChannelRequest = new PointChannelRequest(userId, 1000000, "회원가입 웰컴 포인트");
                requestChannel.addRequest(pointChannelRequest);
                log.debug("Welcome Point request added to channel : {}", userId);
            }

            return "redirect:/login.do";

        } catch (Exception e) {
            log.error("Signup failed: {}", e.getMessage());
            return "redirect:/signup.do";
        }
    }
}