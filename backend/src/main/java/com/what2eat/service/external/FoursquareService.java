package com.what2eat.service.external;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;
import org.springframework.core.ParameterizedTypeReference;

@Service
@RequiredArgsConstructor
@Slf4j
public class FoursquareService {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${api.foursquare.api-key}")
    private String apiKey;
    
    @Value("${api.foursquare.base-url}")
    private String baseUrl;
    
    public Mono<Map<String, Object>> searchRestaurants(BigDecimal latitude, BigDecimal longitude, 
                                                     Integer radius, String category) {
        
        String url = "/places/search";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(baseUrl.replace("https://", ""))
                        .path(url)
                        .queryParam("ll", latitude + "," + longitude)
                        .queryParam("radius", radius)
                        .queryParam("categories", "13065") // Food & Dining category
                        .queryParam("query", category)
                        .queryParam("limit", 50)
                        .build())
                .header("Authorization", apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Foursquare API error: {}", error.getMessage()));
    }
    
    public Mono<Map<String, Object>> getVenueDetails(String venueId) {
        
        String url = "/places/" + venueId;
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(baseUrl.replace("https://", ""))
                        .path(url)
                        .queryParam("fields", "name,location,rating,price,hours,photos,website,tel")
                        .build())
                .header("Authorization", apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Foursquare venue details API error: {}", error.getMessage()));
    }
}