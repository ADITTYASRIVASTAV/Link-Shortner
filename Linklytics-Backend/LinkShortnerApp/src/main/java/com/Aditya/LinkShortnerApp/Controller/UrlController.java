package com.Aditya.LinkShortnerApp.Controller;

import com.Aditya.LinkShortnerApp.DTO.UrlRequest;
import com.Aditya.LinkShortnerApp.DTO.UrlResponse;
import com.Aditya.LinkShortnerApp.Entity.UrlEntity;
import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import com.Aditya.LinkShortnerApp.Exception.ResourceNotFoundException;
import com.Aditya.LinkShortnerApp.Repository.UserRepository;
import com.Aditya.LinkShortnerApp.Service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/urls")
@RequiredArgsConstructor
public class UrlController
{

    private final UrlService urlService;
    private final UserRepository userRepository;

    @PostMapping("/CreateUrl")
    public ResponseEntity<UrlResponse> createUrl(
            @RequestBody UrlRequest urlRequest,
            @AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        UserEntity userEntity = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        UrlResponse urlResponse = urlService.createUrl(urlRequest, userEntity.getId());
        return new ResponseEntity<>(urlResponse, HttpStatus.CREATED);
    }


    @GetMapping("/GetMyUrl")
    public ResponseEntity<List<UrlResponse>> getMyUrl(@AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        UserEntity userEntity = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        List<UrlResponse> urlResponses = urlService.getMyUrls(userEntity.getId());
        return ResponseEntity.ok(urlResponses);
    }

    @GetMapping("/GetUrlById/{id}")
    public ResponseEntity<UrlResponse> getUrlById(@PathVariable Long id,
                                                  @AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        UserEntity userEntity = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        UrlResponse urlResponse = urlService.getUrlById(id, userEntity.getId());
        return ResponseEntity.ok(urlResponse);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> DeleteUrl(@PathVariable Long id,
                                                         @AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        UserEntity userEntity = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Map<String, String> response = new HashMap<>();
        boolean deleted = urlService.deleteUrl(id, userEntity.getId());
        if (deleted) {
            response.put("message", "URL deleted successfully.");
            return ResponseEntity.ok(response);
        } else {
            response.put("message", "No URL found with ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

}
