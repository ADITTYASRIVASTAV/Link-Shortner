package com.Aditya.LinkShortnerApp.Controller;

import com.Aditya.LinkShortnerApp.DTO.OtpRequest;
import com.Aditya.LinkShortnerApp.DTO.VerifyOtpRequest;
import com.Aditya.LinkShortnerApp.Service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController
{
    private final OtpService otpService;
    @PostMapping("/send")
    public ResponseEntity<Map<String, String>> sendOtp(@Valid @RequestBody OtpRequest otpRequest)
    {
        String result = otpService.generateAndSendOtp(
                otpRequest.getEmail(), otpRequest.getPurpose());

        Map<String, String> response = new HashMap<>();
        response.put("message", result);
        return ResponseEntity.ok(response);
    }

    // POST /api/otp/verify
    @PostMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyOtp(@Valid @RequestBody VerifyOtpRequest request)
    {
        boolean verified = otpService.verifyOtp(
                request.getEmail(), request.getOtp(), request.getPurpose());

        Map<String, Object> response = new HashMap<>();
        response.put("verified", verified);
        response.put("message", "OTP verified successfully");
        return ResponseEntity.ok(response);
    }
}
