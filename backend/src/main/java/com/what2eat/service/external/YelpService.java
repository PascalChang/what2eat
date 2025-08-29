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
public class YelpService {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${api.yelp.api-key}")
    private String apiKey;
    
    @Value("${api.yelp.base-url}")
    private String baseUrl;
    
    public Mono<Map<String, Object>> searchBusinesses(BigDecimal latitude, BigDecimal longitude, 
                                                    Integer radius, String category) {
        
        String url = "/businesses/search";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(baseUrl.replace("https://", ""))
                        .path(url)
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("radius", radius)
                        .queryParam("categories", "restaurants")
                        .queryParam("term", category)
                        .queryParam("limit", 50)
                        .build())
                .header("Authorization", "Bearer " + apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Yelp API error: {}", error.getMessage()));
    }
    
    public Mono<Map<String, Object>> getBusinessDetails(String businessId) {
        
        String url = "/businesses/" + businessId;
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(baseUrl.replace("https://", ""))
                        .path(url)
                        .build())
                .header("Authorization", "Bearer " + apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Yelp business details API error: {}", error.getMessage()));
    }
    
    public Mono<Map<String, Object>> getBusinessReviews(String businessId) {
        
        String url = "/businesses/" + businessId + "/reviews";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host(baseUrl.replace("https://", ""))
                        .path(url)
                        .build())
                .header("Authorization", "Bearer " + apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Yelp reviews API error: {}", error.getMessage()));
    }
}