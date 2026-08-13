package com.Aditya.LinkShortnerApp.Controller;

import com.Aditya.LinkShortnerApp.DTO.AuthResponse;
import com.Aditya.LinkShortnerApp.DTO.LoginRequest;
import com.Aditya.LinkShortnerApp.DTO.RegisterRequest;
import com.Aditya.LinkShortnerApp.DTO.ResetPasswordRequest;
import com.Aditya.LinkShortnerApp.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController
{

    private  final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest registerRequest)
            throws Exception
    {
        AuthResponse response = authService.register(registerRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/Login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest)
            throws Exception
    {
        AuthResponse response = authService.Login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request)
    {
        authService.resetPassword(request.getEmail(), request.getNewPassword());
        Map<String, String> response = new HashMap<>();
        response.put("message", "Password reset successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/oauth2/success")
    public ResponseEntity<Map<String, String>> oauthSuccess(
            @RequestParam String token,
            @RequestParam(required = false) String refreshToken)
    {

        Map<String, String> response = new HashMap<>();
        response.put("accessToken", token);
        response.put("message", "OAuth2 login successful");
        if (refreshToken != null) {
            response.put("refreshToken", refreshToken);
        }
        return ResponseEntity.ok(response);
    }

}
