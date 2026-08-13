package com.Aditya.LinkShortnerApp.SecurityOauthJWT;

import com.Aditya.LinkShortnerApp.Configuration.JwtConfig;
import com.Aditya.LinkShortnerApp.Entity.OAuthAccount;
import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import com.Aditya.LinkShortnerApp.Enums.OAuthProvider;
import com.Aditya.LinkShortnerApp.Repository.OAuthAccountRepository;
import com.Aditya.LinkShortnerApp.Repository.UrlRepository;
import com.Aditya.LinkShortnerApp.Repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {
    private final UserRepository userRepository;
    private final OAuthAccountRepository oAuthAccountRepository;
    private final JwtUtils jwtUtils;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        //  Get registrationId reliably from OAuth2AuthenticationToken
        String registrationId = ((OAuth2AuthenticationToken) authentication)
                .getAuthorizedClientRegistrationId();

        String email = extractEmail(oAuth2User, registrationId);
        String name = extractName(oAuth2User, registrationId);
        String providerId = extractProviderId(oAuth2User, registrationId);

        //  Null check on email
        if (email == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Email not found from OAuth2 provider");
            return;
        }

        UserEntity userEntity = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setEmail(email);
                    newUser.setUsername(name);
                    newUser.setPassword("");
                    return userRepository.save(newUser);
                });

        // Save OAuth account if not exists
        OAuthProvider provider = registrationId.equals("google")
                ? OAuthProvider.GOOGLE : OAuthProvider.GITHUB;

        Optional<OAuthAccount> existingAccount =
                oAuthAccountRepository.findByProviderAndProviderId(provider, providerId);

        if (existingAccount.isEmpty()) {
            OAuthAccount oAuthAccount = new OAuthAccount();
            oAuthAccount.setUser(userEntity);
            oAuthAccount.setProvider(provider);
            oAuthAccount.setProviderId(providerId);
            oAuthAccount.setEmail(email);
            oAuthAccount.setName(name);
            oAuthAccountRepository.save(oAuthAccount);
        }

        // Generate JWT tokens
        String token = jwtUtils.generateAccessToken(email, "ROLE_USER");
        String refreshToken = jwtUtils.generateRefreshToken(email);

        // Send both tokens in redirect
        String redirectUrl = "http://localhost:5173/oauth2/callback"
                + "?token=" + token
                + "&refreshToken=" + refreshToken;

        response.sendRedirect(redirectUrl);
    }

    private String extractEmail(OAuth2User oAuth2User, String registrationId) {
        if ("github".equals(registrationId)) {
            String email = oAuth2User.getAttribute("email");
            if (email == null) {
                // GitHub may not return email, fallback to login
                return oAuth2User.getAttribute("login") + "@github.com";
            }
            return email;
        }
        return oAuth2User.getAttribute("email");
    }

    private String extractName(OAuth2User oAuth2User, String registrationId) {
        if ("github".equals(registrationId)) {
            String name = oAuth2User.getAttribute("name");
            return name != null ? name : oAuth2User.getAttribute("login");
        }
        return oAuth2User.getAttribute("name");
    }

    private String extractProviderId(OAuth2User oAuth2User, String registrationId) {
        if ("github".equals(registrationId)) {
            Object id = oAuth2User.getAttribute("id");
            return id != null ? id.toString() : "unknown";
        }
        return oAuth2User.getAttribute("sub");
    }

}


