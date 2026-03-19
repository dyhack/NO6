package com.cl.service.impl;

import com.cl.entity.SyslogEntity;
import com.cl.service.SmsService;
import com.cl.service.SyslogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.regex.Pattern;

/**
 * 短信服务实现类
 */
@Service("smsService")
public class SmsServiceImpl implements SmsService {
    
    @Autowired
    private SyslogService syslogService;
    
    // 手机号正则表达式
    private static final String PHONE_REGEX = "^1[3-9]\\d{9}$";
    
    // 最大重试次数
    private static final int MAX_RETRY = 2;
    
    @Override
    public boolean sendSms(String phone, String content) {
        // 验证手机号
        if (!validatePhone(phone)) {
            logSmsSend(phone, content, "失败", "手机号格式不正确");
            return false;
        }
        
        int retryCount = 0;
        boolean success = false;
        
        // 重试机制
        while (retryCount <= MAX_RETRY && !success) {
            try {
                // 模拟短信发送
                success = simulateSmsSend(phone, content);
                if (success) {
                    logSmsSend(phone, content, "成功", "");
                } else {
                    logSmsSend(phone, content, "失败", "发送失败，正在重试...");
                    retryCount++;
                    // 重试间隔
                    Thread.sleep(1000);
                }
            } catch (Exception e) {
                logSmsSend(phone, content, "失败", e.getMessage());
                retryCount++;
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        if (!success) {
            logSmsSend(phone, content, "失败", "达到最大重试次数");
        }
        
        return success;
    }
    
    @Override
    public boolean validatePhone(String phone) {
        return Pattern.matches(PHONE_REGEX, phone);
    }
    
    /**
     * 模拟短信发送
     */
    private boolean simulateSmsSend(String phone, String content) {
        // 模拟短信发送，这里只是打印日志
        System.out.println("模拟发送短信到 " + phone + "，内容：" + content);
        // 模拟90%的成功率
        return Math.random() < 0.9;
    }
    
    /**
     * 记录短信发送日志
     */
    private void logSmsSend(String phone, String content, String status, String remark) {
        SyslogEntity log = new SyslogEntity();
        log.setUsername("system");
        log.setOperation("短信发送");
        log.setMethod("SmsServiceImpl.sendSms");
        log.setParams("phone=" + phone + ", content=" + content + ", status=" + status + ", remark=" + remark);
        log.setTime(1L);
        log.setIp("127.0.0.1");
        log.setAddtime(new Date());
        syslogService.insert(log);
    }
}
