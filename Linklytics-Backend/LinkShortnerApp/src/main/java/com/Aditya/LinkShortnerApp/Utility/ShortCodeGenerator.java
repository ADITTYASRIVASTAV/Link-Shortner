package com.Aditya.LinkShortnerApp.Utility;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class ShortCodeGenerator
{
    private static final  String  Characters =  "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static  final int CODE_LENGTH = 7;
    private static final SecureRandom Random =  new SecureRandom();

    public String generateShortCode()
    {
        StringBuilder shortCode = new StringBuilder(CODE_LENGTH);
        for(int i=0; i<CODE_LENGTH; i++)
        {
            int RendomIndex =  Random.nextInt(Characters.length());
            shortCode.append(Characters.charAt(RendomIndex));
        }

        return shortCode.toString();
    }
}
