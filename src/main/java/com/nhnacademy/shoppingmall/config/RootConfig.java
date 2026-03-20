package com.nhnacademy.shoppingmall.config;

import com.nhnacademy.shoppingmall.RootBase;
import com.nhnacademy.shoppingmall.common.event.OrderEventListener;
import com.nhnacademy.shoppingmall.common.event.OrderEventPublisher;
import com.nhnacademy.shoppingmall.common.event.UserEventListener;
import com.nhnacademy.shoppingmall.common.event.UserEventPublisher;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.worker.WorkerThread; // 추가
import java.util.List;
import javax.sql.DataSource;
import lombok.extern.slf4j.Slf4j; // 로그용
import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.beans.factory.DisposableBean; // 추가
import org.springframework.beans.factory.InitializingBean; // 추가
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

@Slf4j
@Configuration
@ComponentScan(
        basePackageClasses = { RootBase.class },
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = {Controller.class}
        )
)
public class RootConfig implements InitializingBean, DisposableBean {

    private WorkerThread workerThread;

    @Bean(name = "dataSource")
    public DataSource dataSource(){
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://s4.java21.net:13306/nhn_academy_35");
        dataSource.setUsername("nhn_academy_35");
        dataSource.setPassword("axMR@qTbrJmguez4");
        dataSource.setInitialSize(20);
        dataSource.setMaxTotal(20);
        dataSource.setMaxIdle(20);
        dataSource.setMinIdle(20);
        dataSource.setValidationQuery("select 1");
        dataSource.setTestOnBorrow(true);
        dataSource.setTestOnReturn(true);
        return dataSource;
    }

    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource){
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    public OrderEventPublisher orderEventPublisher(List<OrderEventListener> listeners) {
        OrderEventPublisher publisher = new OrderEventPublisher();
        for (OrderEventListener listener : listeners) {
            publisher.addListener(listener);
        }
        return publisher;
    }

    @Bean
    public UserEventPublisher userEventPublisher(List<UserEventListener> listeners) {
        UserEventPublisher publisher = new UserEventPublisher();
        for (UserEventListener listener : listeners) {
            publisher.addListener(listener);
        }
        return publisher;
    }

    @Bean
    public RequestChannel requestChannel() {
        return new RequestChannel(10);
    }

    @Bean
    public StandardServletMultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        workerThread = new WorkerThread(requestChannel());
        workerThread.start();
        log.info("WorkerThread has started via RootConfig.");
    }

    @Override
    public void destroy() throws Exception {
        if (workerThread != null) {
            workerThread.interrupt();
            log.info("WorkerThread shutdown requested.");
        }
    }
}