package com.Aditya.LinkShortnerApp.Utility;

import org.springframework.stereotype.Component;

@Component
public class UserAgentParser
{
    public String getBrowser( String userAgent)
    {
    if(userAgent==null)
    {
        return "Unknown";
    }

    if(userAgent.contains("Edg"))
    {
        return "Edge";
    }

    if(userAgent.contains("Brave"))
        {
            return "Brave";
        }

    if(userAgent.contains("OPR") || userAgent.contains("Opera"))
    {
        return "Opera";
    }

    if(userAgent.contains("Chrome"))
    {
        return "Chrome";
    }

    if(userAgent.contains("Safari"))
    {
        return "Safari";
    }

    if(userAgent.contains("Firefox"))
    {
        return "Firefox";
    }

        return "Unknown";
    }


    public String getDevice(String userAgent)
    {
       if(userAgent==null)
       {
           return "UnKnown";
       }

        if (userAgent.contains("Mobile") || userAgent.contains("Android") || userAgent.contains("iPhone"))
        {
            return "Mobile";
        }

        if (userAgent.contains("Tablet") || userAgent.contains("iPad"))
        {
            return "Tablet";
        }

        return "Desktop";
    }
}
