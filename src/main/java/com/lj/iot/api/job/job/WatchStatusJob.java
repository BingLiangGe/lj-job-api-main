package com.lj.iot.api.job.job;

import com.lj.iot.feign.app.IntelligenceAppApiFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 主控状态离线定时任务
 */
@Slf4j
@Component
public class WatchStatusJob {


    @Resource
    private IntelligenceAppApiFeignClient intelligenceAppApiFeignClient;

    @Scheduled(cron = "0 0/1 * * * ?")
    public void execute() {
        log.info("智能手表状态任务={}", LocalDateTime.now());
        intelligenceAppApiFeignClient.watchDeviceStatus();
        log.info("智能手表状态任务={}", LocalDateTime.now());
    }
}
