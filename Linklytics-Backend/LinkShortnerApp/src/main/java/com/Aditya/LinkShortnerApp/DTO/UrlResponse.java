package com.Aditya.LinkShortnerApp.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlResponse
{
    private Long id;
    private String originalUrl;
    private String shortCode;
    private String shortUrl;       // full link: http://localhost:8080/aB3x7Kp
    private int clickCount;
    private LocalDateTime createdAt;
}
