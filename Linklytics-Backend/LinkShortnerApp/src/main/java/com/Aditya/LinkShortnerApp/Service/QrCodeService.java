package com.Aditya.LinkShortnerApp.Service;

public interface QrCodeService
{
    byte[] generateQrCode(String text, int width, int height);
    String generateQrCodeBase64(String text, int width, int height);
}
