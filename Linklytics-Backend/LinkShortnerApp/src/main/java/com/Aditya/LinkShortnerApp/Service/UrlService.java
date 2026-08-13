package com.Aditya.LinkShortnerApp.Service;

import com.Aditya.LinkShortnerApp.DTO.UrlRequest;
import com.Aditya.LinkShortnerApp.DTO.UrlResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UrlService
{
    UrlResponse createUrl(UrlRequest request, Long userId);
    boolean deleteUrl(Long id, Long userId);
    List<UrlResponse> getMyUrls(Long userId);
    UrlResponse getUrlById(Long id, Long userId);
}
