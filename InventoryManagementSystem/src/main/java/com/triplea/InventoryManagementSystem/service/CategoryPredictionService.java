package com.triplea.InventoryManagementSystem.service;

import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import io.jsonwebtoken.io.IOException;

@Service
public class CategoryPredictionService {

    private final WebClient webClient;

    public CategoryPredictionService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:5001")
                .build();
    }

    public String predictCategory(MultipartFile imageFile) throws java.io.IOException {
        byte[] imageBytes;
        try {
            imageBytes = imageFile.getBytes();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read image file bytes", e);
        }
    
        WebClient.ResponseSpec responseSpec = webClient.post()
                .uri("/predict")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData("imageFile", new ByteArrayResource(imageBytes) {
                    @Override
                    public String getFilename() {
                        return imageFile.getOriginalFilename();
                    }
                }))
                .retrieve();
    
        Map<String, Object> result = responseSpec
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .block();
    
        if ((int) result.get("status") == 200) {
            return (String) result.get("predictedCategory");
        } else {
            throw new RuntimeException("Failed to predict category: " + result.get("message"));
        }
    }
} 