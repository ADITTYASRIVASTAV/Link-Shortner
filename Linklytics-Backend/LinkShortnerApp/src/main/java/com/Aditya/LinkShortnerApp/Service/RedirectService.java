package com.Aditya.LinkShortnerApp.Service;

import jakarta.servlet.http.HttpServletRequest;

public interface RedirectService
{
    String getOriginalUrl(String shortCode  , HttpServletRequest httprequest);
}
