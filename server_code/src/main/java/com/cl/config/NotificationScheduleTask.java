package com.cl.config;

import com.cl.service.TongzhifasongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificationScheduleTask {

    @Autowired
    private TongzhifasongService tongzhifasongService;

    @Scheduled(cron = "0 0/30 * * * ?")
    public void retryFailedNotifications() {
        tongzhifasongService.retryFailedNotifications();
    }
}
