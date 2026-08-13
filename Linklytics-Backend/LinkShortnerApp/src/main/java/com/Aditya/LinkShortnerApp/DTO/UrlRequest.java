package com.Aditya.LinkShortnerApp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UrlRequest
{
    private String originalUrl;
    private String customAlias;
}
