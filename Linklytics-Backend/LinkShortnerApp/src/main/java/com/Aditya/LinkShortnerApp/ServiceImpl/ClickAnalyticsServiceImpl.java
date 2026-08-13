package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.DTO.AnalyticsResponse;
import com.Aditya.LinkShortnerApp.Entity.ClickAnalyticsEntity;
import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import com.Aditya.LinkShortnerApp.Exception.ResourceNotFoundException;
import com.Aditya.LinkShortnerApp.Repository.ClickAnalyticsRepository;
import com.Aditya.LinkShortnerApp.Repository.UrlRepository;
import com.Aditya.LinkShortnerApp.Service.ClickAnalyticsService;
import com.Aditya.LinkShortnerApp.Utility.UserAgentParser;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ClickAnalyticsServiceImpl implements ClickAnalyticsService
{
       private final ClickAnalyticsRepository clickAnalyticsRepository;
       private final UrlRepository urlRepository;
       private final UserAgentParser userAgentParser;
    @Override
    public void trackClick(UrlEntity urlEntity, HttpServletRequest httprequest) {
        String userAgent = httprequest.getHeader("User-Agent");
        String referer = httprequest.getHeader("Referer");
        ClickAnalyticsEntity clickAnalyticsEntity = new ClickAnalyticsEntity();
        clickAnalyticsEntity.setUrlEntity(urlEntity);
        clickAnalyticsEntity.setIpAddress(httprequest.getRemoteAddr());
        clickAnalyticsEntity.setReferrer(referer != null ? referer : "Direct");
        clickAnalyticsEntity.setDevice(userAgentParser.getDevice(userAgent));
        clickAnalyticsEntity.setBrowser(userAgentParser.getBrowser(userAgent));
        clickAnalyticsRepository.save(clickAnalyticsEntity);
    }

    @Override
    public AnalyticsResponse getAnalytics(String shortCode) {
        UrlEntity urlEntity = urlRepository.findByShorterUrl(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("URL not found: " + shortCode));
        List<ClickAnalyticsEntity> clicks = clickAnalyticsRepository.findByUrlEntityId(urlEntity.getId());
        Map<String, Integer> referrerStats = new HashMap<>();
        Map<String, Integer> deviceStats = new HashMap<>();
        Map<String, Integer> browserStats = new HashMap<>();
        for (ClickAnalyticsEntity click : clicks) {
            referrerStats.merge(click.getReferrer(), 1, Integer::sum);
            deviceStats.merge(click.getDevice(), 1, Integer::sum);
            browserStats.merge(click.getBrowser(), 1, Integer::sum);
        }
        return AnalyticsResponse.builder()
                .urlId(urlEntity.getId())
                .shortCode(shortCode)
                .referrerStats(referrerStats)
                .deviceStats(deviceStats)
                .browserStats(browserStats)
                .build();
    }


}
