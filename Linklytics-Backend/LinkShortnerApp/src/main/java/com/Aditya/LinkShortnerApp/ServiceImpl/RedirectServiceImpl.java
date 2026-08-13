package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import com.Aditya.LinkShortnerApp.Exception.ResourceNotFoundException;
import com.Aditya.LinkShortnerApp.Exception.UrlExpiredException;
import com.Aditya.LinkShortnerApp.Repository.UrlRepository;
import com.Aditya.LinkShortnerApp.Service.ClickAnalyticsService;
import com.Aditya.LinkShortnerApp.Service.RedirectService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedirectServiceImpl implements RedirectService
{

    private final UrlRepository urlRepository;
    private final ClickAnalyticsService AnalyticsService;

    @Override
    public String getOriginalUrl(String shortCode, HttpServletRequest httprequest) {
        UrlEntity urlEntity = urlRepository.findByShorterUrl(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("Url not found: " + shortCode));
        if (urlEntity.getExpireAT() != null && urlEntity.getExpireAT()
                .isBefore(java.time.LocalDateTime.now())) {
            throw new UrlExpiredException("URL has expired: " + shortCode);
        }
        urlEntity.setClickCount(urlEntity.getClickCount() + 1);
        urlRepository.save(urlEntity);
        AnalyticsService.trackClick(urlEntity, httprequest);
        return urlEntity.getOriginalUrl();
    }
}
