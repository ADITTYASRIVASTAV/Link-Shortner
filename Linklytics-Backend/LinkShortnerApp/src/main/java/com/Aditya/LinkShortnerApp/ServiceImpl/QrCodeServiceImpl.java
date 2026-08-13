package com.Aditya.LinkShortnerApp.ServiceImpl;

import com.Aditya.LinkShortnerApp.Service.QrCodeService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

@Service
public class QrCodeServiceImpl implements QrCodeService
{
    @Override
    public byte[] generateQrCode(String text, int width, int height)
    {
        try
        {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

            return outputStream.toByteArray();
        }
        catch (WriterException | IOException e)
        {
            throw new RuntimeException("Failed to generate QR code: " + e.getMessage());
        }
    }

    @Override
    public String generateQrCodeBase64(String text, int width, int height)
    {
        byte[] qrBytes = generateQrCode(text, width, height);
        return Base64.getEncoder().encodeToString(qrBytes);
    }
}

