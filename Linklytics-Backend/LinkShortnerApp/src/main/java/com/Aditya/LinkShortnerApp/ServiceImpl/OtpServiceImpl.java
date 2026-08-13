package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.Entity.OtpEntity;
import com.Aditya.LinkShortnerApp.Repository.OtpRepository;
import com.Aditya.LinkShortnerApp.Service.OtpService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService
{
    private final OtpRepository otpRepository;
    private final JavaMailSender mailSender;

    private static final int OTP_LENGTH = 6;
    private static final int OTP_EXPIRY_MINUTES = 5;

    @Override
    @Transactional
    public String generateAndSendOtp(String email, String purpose)
    {
        String otp = generateOtp();

        OtpEntity otpEntity = new OtpEntity();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setPurpose(purpose);
        otpEntity.setExpiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES));
        otpEntity.setVerified(false);
        otpRepository.save(otpEntity);

        sendOtpEmail(email, otp, purpose);

        return "OTP sent successfully to " + email;
    }

    @Override
    public boolean verifyOtp(String email, String otp, String purpose)
    {
        Optional<OtpEntity> otpEntityOpt = otpRepository
                .findTopByEmailAndPurposeAndVerifiedFalseOrderByCreatedAtDesc(email, purpose);

        if (otpEntityOpt.isEmpty())
        {
            throw new RuntimeException("No OTP found. Please request a new OTP.");
        }

        OtpEntity otpEntity = otpEntityOpt.get();

        if (otpEntity.getExpiresAt().isBefore(LocalDateTime.now()))
        {
            throw new RuntimeException("OTP has expired. Please request a new OTP.");
        }

        if (!otpEntity.getOtp().equals(otp))
        {
            throw new RuntimeException("Invalid OTP. Please try again.");
        }

        otpEntity.setVerified(true);
        otpRepository.save(otpEntity);
        return true;
    }

    @Override
    @Transactional
    public void cleanupExpiredOtps()
    {
        otpRepository.deleteByExpiresAtBefore(LocalDateTime.now());
    }

    private String generateOtp()
    {
        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < OTP_LENGTH; i++)
        {
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }

    private void sendOtpEmail(String email, String otp, String purpose)
    {
        String subject;
        String body;

        switch (purpose.toUpperCase())
        {
            case "REGISTRATION":
                subject = "LinkLytics - Verify Your Email";
                body = "Welcome to LinkLytics!\n\n"
                        + "Your OTP for email verification is: " + otp + "\n\n"
                        + "This OTP is valid for " + OTP_EXPIRY_MINUTES + " minutes.\n\n"
                        + "If you didn't request this, please ignore this email.";
                break;
            case "PASSWORD_RESET":
                subject = "LinkLytics - Password Reset OTP";
                body = "You requested a password reset.\n\n"
                        + "Your OTP is: " + otp + "\n\n"
                        + "This OTP is valid for " + OTP_EXPIRY_MINUTES + " minutes.\n\n"
                        + "If you didn't request this, please secure your account.";
                break;
            default:
                subject = "LinkLytics - Your OTP";
                body = "Your OTP is: " + otp + "\n\n"
                        + "This OTP is valid for " + OTP_EXPIRY_MINUTES + " minutes.";
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom("rajshrivastav1456@gmail.com");

        try
        {
            mailSender.send(message);
        }
        catch (Exception e)
        {
            throw new RuntimeException("Failed to send OTP email: " + e.getMessage());
        }
    }
}
