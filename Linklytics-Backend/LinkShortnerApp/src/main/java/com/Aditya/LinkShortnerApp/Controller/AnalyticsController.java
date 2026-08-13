package com.Aditya.LinkShortnerApp.Controller;

import com.Aditya.LinkShortnerApp.DTO.AnalyticsResponse;
import com.Aditya.LinkShortnerApp.Service.ClickAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController
{
    private final ClickAnalyticsService AnalyticsService;

    @GetMapping("/urls/{shortCode}")
    public ResponseEntity<AnalyticsResponse> getAnalytics(@PathVariable String shortCode)
    {
        AnalyticsResponse analyticsResponse = AnalyticsService.getAnalytics(shortCode);
        return ResponseEntity.ok(analyticsResponse);
    }

}
