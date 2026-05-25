package com.example.bai3.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TransactionAspect {
    @Before("@annotation(com.example.bai3.annotation.RequireOtp)")
    public void processInternationalPayment(JoinPoint joinPoint) {
        String otp = (String) joinPoint.getArgs()[1];
        if (otp == null || !otp.equals("123456")) {
            throw new RuntimeException("OTP không hợp lệ");
        }
    }

    @Before("@annotation(com.example.bai3.annotation.RequireManagerApproval)")
    public void processRefund(JoinPoint joinPoint) {
        String role = (String) joinPoint.getArgs()[1];
        if (role == null || !role.equalsIgnoreCase("manager")) {
            throw new RuntimeException("Vai trò không hợp lệ");
        }
    }
}
