package com.Aditya.LinkShortnerApp.Exception;

public class ResourceNotFoundException extends  RuntimeException
{
    public ResourceNotFoundException(String message)
    {
        super(message);
    }
}
