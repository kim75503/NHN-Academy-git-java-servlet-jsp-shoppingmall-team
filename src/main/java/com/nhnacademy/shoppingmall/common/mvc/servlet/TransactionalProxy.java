package com.nhnacademy.shoppingmall.common.mvc.servlet;

import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.transaction.Transactional;


public class TransactionalProxy implements BaseController {

    private final BaseController baseController;

    public TransactionalProxy(final BaseController baseController){
        this.baseController = baseController;
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {

        try {
            if (baseController.getClass().isAnnotationPresent(Transactional.class)) {
                DbConnectionThreadLocal.initialize();

                String view = baseController.execute(req, resp);
                return view;
            }

        }catch (Throwable e){
            DbConnectionThreadLocal.setSqlError(true);
            throw new RuntimeException(e);
        }finally {
            DbConnectionThreadLocal.reset();
        }
        return baseController.execute(req, resp);




    }
}
