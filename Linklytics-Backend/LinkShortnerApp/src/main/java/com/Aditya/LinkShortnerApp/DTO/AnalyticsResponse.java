package com.Aditya.LinkShortnerApp.DTO;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsResponse
{

    private Long urlId;
    private String shortCode;
    private Map<String, Integer> referrerStats;
    private Map<String, Integer> deviceStats;
    private Map<String, Integer> browserStats;

}
