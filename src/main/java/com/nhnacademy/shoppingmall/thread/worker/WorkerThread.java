package com.nhnacademy.shoppingmall.thread.worker;

import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WorkerThread extends Thread {
    private final RequestChannel requestChannel;

    public WorkerThread(RequestChannel requestChannel) {
        super("WorkerThread-Spring-Managed");
        this.requestChannel = requestChannel;
    }

    @Override
    public void run() {
        log.info("{} 가동 시작 (Spring Transaction Mode)", Thread.currentThread().getName());

        while (!Thread.currentThread().isInterrupted()) {
            try {
                ChannelRequest channelRequest = requestChannel.getRequest();

                channelRequest.execute();

                log.debug("비동기 요청 처리 완료: {}", channelRequest.getClass().getSimpleName());

            } catch (InterruptedException e) {
                log.warn("{} 중단 신호를 받았습니다.", Thread.currentThread().getName());
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("비동기 작업 실행 중 예외 발생: ", e);
            }
        }
        log.info("{} 가동 종료", Thread.currentThread().getName());
    }
}