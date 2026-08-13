package com.Aditya.LinkShortnerApp.Service;

import com.Aditya.LinkShortnerApp.DTO.AnalyticsResponse;
import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import jakarta.servlet.http.HttpServletRequest;

public interface ClickAnalyticsService
{
    void trackClick(UrlEntity url, HttpServletRequest request);
    AnalyticsResponse getAnalytics(String shortCode);
}
