package com.lj.iot.api.job.job;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 操作记录定时任务
 */
@Slf4j
@Component
public class operationLogRemoveJob {

    @Scheduled(cron = "0 0/30 * *  * ?")
    public void execute() {
    }
}