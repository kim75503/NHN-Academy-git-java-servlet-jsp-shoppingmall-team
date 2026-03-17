package com.nhnacademy.shoppingmall.common.listener;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.worker.WorkerThread;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.annotation.WebListener;
import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.sql.SQLException;
import java.time.LocalDateTime;

@WebListener
@Slf4j
public class ApplicationListener implements ServletContextListener {
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl(), null);
    private WorkerThread workerThread;
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        //todo#12 application 시작시 테스트 계정인 admin,user 등록합니다. 만약 존재하면 등록하지 않습니다.
        RequestChannel requestChannel = new RequestChannel(10);
        sce.getServletContext().setAttribute("requestChannel", requestChannel);

        workerThread = new WorkerThread(requestChannel);
        workerThread.start();
        log.debug("WorkerThread (Queue Size: 10) has started.");
        try{
            DbConnectionThreadLocal.initialize();

            if(userService.getUser("admin") == null){
                userService.saveUser(new User(
                        "admin", "admin", "12345", "20020401",
                        User.Auth.ROLE_ADMIN, 1000000, LocalDateTime.now(), null

                ), requestChannel);
            }

            if(userService.getUser("user") == null){
                userService.saveUser(new User(
                        "user", "user", "12345", "20020405",
                        User.Auth.ROLE_USER, 1000000, LocalDateTime.now(), null

                ), requestChannel);
            }
        }catch (Exception e){
            DbConnectionThreadLocal.setSqlError(true);
            throw new RuntimeException(e);
        }finally {
            DbConnectionThreadLocal.reset();
        }

    }
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (workerThread != null) {
            workerThread.interrupt();
            log.info("WorkerThread shutdown requested.");
        }
    }
}
