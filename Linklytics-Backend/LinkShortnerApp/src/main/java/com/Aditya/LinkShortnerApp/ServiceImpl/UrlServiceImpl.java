package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.DTO.UrlRequest;
import com.Aditya.LinkShortnerApp.DTO.UrlResponse;
import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import com.Aditya.LinkShortnerApp.Exception.ResourceNotFoundException;
import com.Aditya.LinkShortnerApp.Repository.ClickAnalyticsRepository;
import com.Aditya.LinkShortnerApp.Repository.UrlRepository;
import com.Aditya.LinkShortnerApp.Repository.UserRepository;
import com.Aditya.LinkShortnerApp.Service.UrlService;
import com.Aditya.LinkShortnerApp.Utility.ShortCodeGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;
    private final UserRepository userRepository;
    private final ClickAnalyticsRepository clickAnalyticsRepository;
    private final ShortCodeGenerator shortCodeGenerator;

    private static final List<String> RESERVED_KEYWORDS = Arrays.asList(
            "api", "auth", "admin", "login", "logout", "register",
            "oauth2", "redirect", "urls", "health", "metrics",
            "swagger", "docs", "actuator", "error", "favicon"
    );

    @Value("${app.base-url}")
    private String baseUrl;

    @Override
    public UrlResponse createUrl(UrlRequest request, Long userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        String shortCode;

        if (request.getCustomAlias() != null && !request.getCustomAlias().trim().isEmpty()) {
            String customAlias = request.getCustomAlias().trim();

            if (customAlias.length() > 50) {
                throw new RuntimeException("Custom alias cannot exceed 50 characters");
            }
            if (customAlias.length() < 3) {
                throw new RuntimeException("Custom alias must be at least 3 characters");
            }

            if (!customAlias.matches("^[a-zA-Z0-9-_]+$")) {
                throw new RuntimeException("Custom alias can only contain letters, numbers, hyphens, and underscores");
            }

            if (RESERVED_KEYWORDS.contains(customAlias.toLowerCase())) {
                throw new RuntimeException("Custom alias '" + customAlias + "' is reserved");
            }

            if (urlRepository.existsByShorterUrl(customAlias)) {
                throw new RuntimeException("Custom alias '" + customAlias + "' is already taken");
            }

            shortCode = customAlias;
        } else {
            do {
                shortCode = shortCodeGenerator.generateShortCode();
            } while (urlRepository.existsByShorterUrl(shortCode));
        }

        UrlEntity urlEntity = new UrlEntity();
        urlEntity.setOriginalUrl(request.getOriginalUrl());
        urlEntity.setShorterUrl(shortCode);
        urlEntity.setUser(user);
        urlEntity.setClickCount(0);

        return mapToResponse(urlRepository.save(urlEntity));
    }

    @Override
    public boolean deleteUrl(Long id, Long userId) {
        UrlEntity urlEntity = urlRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("URL not found: " + id));
        if (urlEntity.getUser().getId() != userId.intValue()) {
            throw new RuntimeException("Unauthorized — you don't own this URL");
        }
        // Delete all child click_analytics records first to avoid FK constraint violation
        clickAnalyticsRepository.deleteAll(clickAnalyticsRepository.findByUrlEntityId(id));
        urlRepository.delete(urlEntity);
        return true;
    }

    @Override
    public List<UrlResponse> getMyUrls(Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        List<UrlEntity> userUrls = urlRepository.findByUserId(userId);

        return userUrls.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UrlResponse getUrlById(Long id, Long userId) {
        UrlEntity urlEntity = urlRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No URL found with ID: " + id));

        if (urlEntity.getUser().getId() != userId.intValue()) {
            throw new RuntimeException("Unauthorized — you don't own this URL");
        }

        return mapToResponse(urlEntity);
    }

    private UrlResponse mapToResponse(UrlEntity urlEntity) {
        return UrlResponse.builder()
                .id(urlEntity.getId())
                .originalUrl(urlEntity.getOriginalUrl())
                .shortCode(urlEntity.getShorterUrl())
                .shortUrl(baseUrl + "/" + urlEntity.getShorterUrl())
                .clickCount(urlEntity.getClickCount())
                .createdAt(urlEntity.getCreatedAT())
                .build();
    }
}

