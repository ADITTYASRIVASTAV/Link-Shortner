package com.Aditya.LinkShortnerApp.Service;

public interface OtpService
{
    String generateAndSendOtp(String email, String purpose);
    boolean verifyOtp(String email, String otp, String purpose);
    void cleanupExpiredOtps();
}

