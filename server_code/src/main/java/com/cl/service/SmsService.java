package com.cl.service;

/**
 * 短信服务接口
 */
public interface SmsService {
    
    /**
     * 发送短信
     * @param phone 手机号
     * @param content 短信内容
     * @return 是否发送成功
     */
    boolean sendSms(String phone, String content);
    
    /**
     * 验证手机号格式是否正确
     * @param phone 手机号
     * @return 是否正确
     */
    boolean validatePhone(String phone);
}
