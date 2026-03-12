package com.nhnacademy.shoppingmall.thread.worker;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WorkerThread extends Thread {
    private final RequestChannel requestChannel;

    public WorkerThread(RequestChannel requestChannel) {
        this.requestChannel = requestChannel;
    }

    @Override
    public void run() {
        log.info("WorkerThread 가동");

        while (!Thread.currentThread().isInterrupted()) {
            try {
                ChannelRequest channelRequest = requestChannel.getRequest();
                log.info("비동기 요청 처리 시작: {}", channelRequest.getClass().getSimpleName());

                DbConnectionThreadLocal.initialize();

                try {
                    channelRequest.execute();
                } catch (Exception e) {
                    DbConnectionThreadLocal.setSqlError(true);
                    log.error("비동기 로직 실행 중 에러 발생: ", e);
                } finally {
                    try {
                        DbConnectionThreadLocal.reset();
                    } catch (Exception e) {
                        log.error("DbConnectionThreadLocal.reset() 중 에러: ", e);
                    }
                }

            } catch (InterruptedException e) {
                log.warn("WorkerThread 중단됨.");
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("WorkerThread 루프 내부 알 수 없는 에러: ", e);
            }
        }
    }
}