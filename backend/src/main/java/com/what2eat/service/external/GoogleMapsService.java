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
public class GoogleMapsService {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${api.google.maps.api-key}")
    private String apiKey;
    
    @Value("${api.google.maps.base-url}")
    private String baseUrl;
    
    @Value("${api.google.places.base-url}")
    private String placesBaseUrl;
    
    public Mono<Integer> calculateTravelTime(BigDecimal fromLat, BigDecimal fromLng, 
                                           BigDecimal toLat, BigDecimal toLng, 
                                           String transportMode) {
        
        String url = baseUrl + "/distancematrix/json";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(url.replace(baseUrl, ""))
                        .queryParam("origins", fromLat + "," + fromLng)
                        .queryParam("destinations", toLat + "," + toLng)
                        .queryParam("mode", mapTransportMode(transportMode))
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .map(response -> extractTravelTime(response))
                .doOnError(error -> log.error("Google Maps Distance Matrix API error: {}", error.getMessage()))
                .onErrorReturn(0);
    }
    
    public Mono<Map<String, Object>> searchNearbyRestaurants(BigDecimal latitude, BigDecimal longitude, 
                                                            Integer radius, String type) {
        
        String url = placesBaseUrl + "/nearbysearch/json";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(url.replace(placesBaseUrl, ""))
                        .queryParam("location", latitude + "," + longitude)
                        .queryParam("radius", radius)
                        .queryParam("type", "restaurant")
                        .queryParam("keyword", type)
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Google Places API error: {}", error.getMessage()));
    }
    
    public Mono<Map<String, Object>> getPlaceDetails(String placeId) {
        
        String url = placesBaseUrl + "/details/json";
        
        return webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(url.replace(placesBaseUrl, ""))
                        .queryParam("place_id", placeId)
                        .queryParam("fields", "name,rating,formatted_phone_number,website,opening_hours,photos,reviews")
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .doOnError(error -> log.error("Google Place Details API error: {}", error.getMessage()));
    }
    
    private String mapTransportMode(String mode) {
        if (mode == null) return "driving";
        
        return switch (mode.toLowerCase()) {
            case "walking" -> "walking";
            case "transit" -> "transit";
            case "bicycling" -> "bicycling";
            default -> "driving";
        };
    }
    
    private Integer extractTravelTime(Map<String, Object> response) {
        try {
            Map<String, Object> rows = (Map<String, Object>) ((java.util.List<?>) response.get("rows")).get(0);
            Map<String, Object> elements = (Map<String, Object>) ((java.util.List<?>) rows.get("elements")).get(0);
            Map<String, Object> duration = (Map<String, Object>) elements.get("duration");
            Integer seconds = (Integer) duration.get("value");
            return seconds / 60; // 轉換為分鐘
        } catch (Exception e) {
            log.error("Failed to extract travel time from Google Maps response: {}", e.getMessage());
            return 0;
        }
    }
}