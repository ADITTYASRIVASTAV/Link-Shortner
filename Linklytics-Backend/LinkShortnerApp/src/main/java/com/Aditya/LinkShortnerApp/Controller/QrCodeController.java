package com.Aditya.LinkShortnerApp.Controller;

import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import com.Aditya.LinkShortnerApp.Exception.ResourceNotFoundException;
import com.Aditya.LinkShortnerApp.Repository.UrlRepository;
import com.Aditya.LinkShortnerApp.Service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/qrcode")
@RequiredArgsConstructor
public class QrCodeController
{
    private final QrCodeService qrCodeService;
    private final UrlRepository urlRepository;

    @Value("${app.base-url}")
    private String baseUrl;

    // GET /api/qrcode/{shortCode} → returns QR code as PNG image
    @GetMapping("/{shortCode}")
    public ResponseEntity<byte[]> getQrCodeImage(
            @PathVariable String shortCode,
            @RequestParam(defaultValue = "250") int width,
            @RequestParam(defaultValue = "250") int height)
    {
        UrlEntity urlEntity = urlRepository.findByShorterUrl(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("URL not found: " + shortCode));

        String fullUrl = baseUrl + "/" + urlEntity.getShorterUrl();
        byte[] qrImage = qrCodeService.generateQrCode(fullUrl, width, height);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setContentLength(qrImage.length);

        return new ResponseEntity<>(qrImage, headers, HttpStatus.OK);
    }

    // GET /api/qrcode/{shortCode}/base64 → returns QR code as Base64 string
    @GetMapping("/{shortCode}/base64")
    public ResponseEntity<Map<String, String>> getQrCodeBase64(
            @PathVariable String shortCode,
            @RequestParam(defaultValue = "250") int width,
            @RequestParam(defaultValue = "250") int height)
    {
        UrlEntity urlEntity = urlRepository.findByShorterUrl(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("URL not found: " + shortCode));

        String fullUrl = baseUrl + "/" + urlEntity.getShorterUrl();
        String base64 = qrCodeService.generateQrCodeBase64(fullUrl, width, height);

        Map<String, String> response = new HashMap<>();
        response.put("shortCode", shortCode);
        response.put("shortUrl", fullUrl);
        response.put("qrCodeBase64", "data:image/png;base64," + base64);
        return ResponseEntity.ok(response);
    }
}

