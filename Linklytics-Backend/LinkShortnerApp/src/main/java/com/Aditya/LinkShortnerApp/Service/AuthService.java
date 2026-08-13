package com.Aditya.LinkShortnerApp.Service;

import com.Aditya.LinkShortnerApp.DTO.AuthResponse;
import com.Aditya.LinkShortnerApp.DTO.LoginRequest;
import com.Aditya.LinkShortnerApp.DTO.RegisterRequest;

public interface AuthService
{
    AuthResponse register(RegisterRequest registerRequest) throws  Exception;
    AuthResponse Login(LoginRequest loginRequest) throws Exception;
    void resetPassword(String email, String newPassword);
}
