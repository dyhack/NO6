package com.cl.service;

/**
 * 短信服务接口
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface SmsService {

    /**
     * 发送短信
     * @param phoneNumber 手机号码
     * @param message 短信内容
     * @return 是否发送成功
     */
    boolean sendSms(String phoneNumber, String message);

    /**
     * 发送短信（带重试机制）
     * @param phoneNumber 手机号码
     * @param message 短信内容
     * @param maxRetries 最大重试次数
     * @return 是否发送成功
     */
    boolean sendSmsWithRetry(String phoneNumber, String message, int maxRetries);

    /**
     * 验证手机号码格式
     * @param phoneNumber 手机号码
     * @return 是否有效
     */
    boolean isValidPhoneNumber(String phoneNumber);
}
