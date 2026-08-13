package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.DTO.AuthResponse;
import com.Aditya.LinkShortnerApp.DTO.LoginRequest;
import com.Aditya.LinkShortnerApp.DTO.RegisterRequest;
import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import com.Aditya.LinkShortnerApp.Enums.Role;
import com.Aditya.LinkShortnerApp.Repository.UserRepository;
import com.Aditya.LinkShortnerApp.SecurityOauthJWT.JwtUtils;
import com.Aditya.LinkShortnerApp.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService
{

     private final UserRepository userRepository;
     private final PasswordEncoder passwordEncoder;
     private final JwtUtils jwtUtils;
     private final AuthenticationManager authenticationManager;
    @Override
    public AuthResponse register(RegisterRequest registerRequest) throws Exception
    {
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        UserEntity user = new UserEntity();
        user.setUsername(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
        return generateAuthResponse(user);
    }

    @Override
    public AuthResponse Login(LoginRequest loginRequest) throws Exception {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()));
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Password is incorrect");
        } catch (DisabledException e) {
            throw new RuntimeException("Account is disabled");
        }

        UserEntity user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        return generateAuthResponse(user);
    }

    @Override
    public void resetPassword(String email, String newPassword)
    {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }


    private AuthResponse generateAuthResponse(UserEntity user)
    {
        String accessToken = jwtUtils.generateAccessToken(
                user.getEmail(), user.getRole().name());
        String refreshToken = jwtUtils.generateRefreshToken(user.getEmail());
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .name(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}
