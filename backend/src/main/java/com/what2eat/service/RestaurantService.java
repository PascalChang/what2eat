package com.what2eat.service;

import com.what2eat.dto.*;
import com.what2eat.entity.Restaurant;
import com.what2eat.repository.RestaurantRepository;
import com.what2eat.service.external.GoogleMapsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RestaurantService {
    
    private final RestaurantRepository restaurantRepository;
    private final GoogleMapsService googleMapsService;
    
    @Value("${what2eat.search.default-radius}")
    private Integer defaultRadius;
    
    @Value("${what2eat.search.default-limit}")
    private Integer defaultLimit;
    
    @Value("${what2eat.search.default-max-travel-time}")
    private Integer defaultMaxTravelTime;
    
    public Mono<Map<String, Object>> searchRestaurants(RestaurantSearchRequest request) {
        
        BigDecimal latitude = BigDecimal.valueOf(request.getLatitude());
        BigDecimal longitude = BigDecimal.valueOf(request.getLongitude());
        Double radiusKm = (request.getRadius() != null ? request.getRadius() : defaultRadius) / 1000.0;
        Integer limit = request.getLimit() != null ? request.getLimit() : defaultLimit;
        Integer maxTravelTime = request.getTime() != null ? request.getTime() : defaultMaxTravelTime;
        String sortBy = request.getSort() != null ? request.getSort() : "distance";
        
        try {
            List<Restaurant> results;
            Long totalCount;
            
            if (request.getTypes() != null && !request.getTypes().isEmpty()) {
                results = restaurantRepository.findByTypesOrderByRating(request.getTypes());
                totalCount = restaurantRepository.countByTypes(request.getTypes());
            } else {
                results = restaurantRepository.findAllOrderByRating();
                totalCount = restaurantRepository.countAll();
            }
            
            List<RestaurantResponse> restaurants = results.stream()
                    .map(restaurant -> mapToRestaurantResponse(restaurant, latitude, longitude))
                    .filter(restaurant -> {
                        // 距離過濾 - 將 radius 從公尺轉換為公里
                        Double maxDistanceKm = (request.getRadius() != null ? request.getRadius() : defaultRadius) / 1000.0;
                        return restaurant.getDistance() <= maxDistanceKm * 1000;
                    })
                    .sorted((r1, r2) -> {
                        // 排序邏輯
                        return switch (sortBy) {
                            case "rating" -> Double.compare(
                                r2.getRating() != null ? r2.getRating().doubleValue() : 0.0,
                                r1.getRating() != null ? r1.getRating().doubleValue() : 0.0
                            );
                            case "popularity" -> Double.compare(
                                r2.getRating() != null ? r2.getRating().doubleValue() : 0.0,
                                r1.getRating() != null ? r1.getRating().doubleValue() : 0.0
                            );
                            default -> Integer.compare(r1.getDistance(), r2.getDistance());
                        };
                    })
                    .limit(limit)
                    .collect(Collectors.toList());
            
            return Mono.fromCallable(() -> filterByTravelTime(restaurants, request, maxTravelTime))
                    .map(filteredRestaurants -> {
                        Map<String, Object> response = new HashMap<>();
                        response.put("restaurants", filteredRestaurants);
                        response.put("totalCount", totalCount);
                        response.put("searchParams", createSearchParams(request));
                        return response;
                    });
                    
        } catch (Exception e) {
            log.error("Error searching restaurants: {}", e.getMessage());
            return Mono.error(new RuntimeException("搜尋餐廳時發生錯誤"));
        }
    }
    
    public Mono<RestaurantDetailResponse> getRestaurantDetail(Long restaurantId, Double userLatitude, Double userLongitude) {
        
        return Mono.fromCallable(() -> restaurantRepository.findById(restaurantId))
                .flatMap(optionalRestaurant -> {
                    if (optionalRestaurant.isEmpty()) {
                        return Mono.error(new RuntimeException("找不到指定的餐廳"));
                    }
                    
                    Restaurant restaurant = optionalRestaurant.get();
                    RestaurantDetailResponse response = mapToRestaurantDetailResponse(restaurant);
                    
                    if (userLatitude != null && userLongitude != null) {
                        return calculateDistanceAndTime(restaurant, userLatitude, userLongitude, "driving")
                                .map(distanceAndTime -> {
                                    response.setDistance(distanceAndTime.getDistance());
                                    response.setTravelTime(distanceAndTime.getTravelTime());
                                    return response;
                                });
                    }
                    
                    return Mono.just(response);
                });
    }
    
    private List<RestaurantResponse> filterByTravelTime(List<RestaurantResponse> restaurants, 
                                                       RestaurantSearchRequest request, 
                                                       Integer maxTravelTime) {
        
        if (request.getTransport() == null) {
            return restaurants;
        }
        
        return restaurants.stream()
                .filter(restaurant -> {
                    if (restaurant.getTravelTime() == null) {
                        calculateTravelTimeSync(restaurant, request);
                    }
                    return restaurant.getTravelTime() == null || restaurant.getTravelTime() <= maxTravelTime;
                })
                .collect(Collectors.toList());
    }
    
    private void calculateTravelTimeSync(RestaurantResponse restaurant, RestaurantSearchRequest request) {
        try {
            Integer travelTime = googleMapsService.calculateTravelTime(
                    BigDecimal.valueOf(request.getLatitude()),
                    BigDecimal.valueOf(request.getLongitude()),
                    restaurant.getLatitude(),
                    restaurant.getLongitude(),
                    request.getTransport()
            ).block();
            
            restaurant.setTravelTime(travelTime);
            
            if (travelTime != null && travelTime > 0) {
                Double distanceKm = restaurant.getDistance() / 1000.0;
                restaurant.setDistance((int) (distanceKm * 1000));
            }
            
        } catch (Exception e) {
            log.warn("Failed to calculate travel time for restaurant {}: {}", restaurant.getId(), e.getMessage());
            restaurant.setTravelTime(null);
        }
    }
    
    private Mono<DistanceAndTime> calculateDistanceAndTime(Restaurant restaurant, Double userLatitude, Double userLongitude, String transport) {
        
        BigDecimal userLat = BigDecimal.valueOf(userLatitude);
        BigDecimal userLng = BigDecimal.valueOf(userLongitude);
        
        Double distance = restaurantRepository.calculateDistanceToRestaurant(restaurant.getId(), userLat, userLng);
        
        return googleMapsService.calculateTravelTime(userLat, userLng, restaurant.getLatitude(), restaurant.getLongitude(), transport)
                .map(travelTime -> DistanceAndTime.builder()
                        .distance(distance != null ? (int) (distance * 1000) : 0)
                        .travelTime(travelTime)
                        .build());
    }
    
    private RestaurantResponse mapToRestaurantResponse(Restaurant restaurant, BigDecimal userLat, BigDecimal userLng) {
        // 計算距離 (暫時使用簡單方法)
        double distance = calculateSimpleDistance(
                userLat.doubleValue(), userLng.doubleValue(),
                restaurant.getLatitude().doubleValue(), restaurant.getLongitude().doubleValue()
        );
        
        return RestaurantResponse.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .type(restaurant.getType())
                .address(restaurant.getAddress())
                .latitude(restaurant.getLatitude())
                .longitude(restaurant.getLongitude())
                .rating(restaurant.getRating())
                .distance((int) (distance * 1000))
                .priceLevel(restaurant.getPriceLevel())
                .photoUrl(extractFirstPhotoUrl(restaurant.getPhotoUrls()))
                .isOpen(true) // TODO: 實際營業時間判斷
                .build();
    }
    
    private double calculateSimpleDistance(double lat1, double lng1, double lat2, double lng2) {
        final int R = 6371; // 地球半徑，公里
        double latDistance = Math.toRadians(lat2 - lat1);
        double lngDistance = Math.toRadians(lng2 - lng1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lngDistance / 2) * Math.sin(lngDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
    
    private RestaurantDetailResponse mapToRestaurantDetailResponse(Restaurant restaurant) {
        return RestaurantDetailResponse.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .type(restaurant.getType())
                .address(restaurant.getAddress())
                .latitude(restaurant.getLatitude())
                .longitude(restaurant.getLongitude())
                .rating(restaurant.getRating())
                .phone(restaurant.getPhone())
                .website(restaurant.getWebsite())
                .priceLevel(restaurant.getPriceLevel())
                .openingHours(parseOpeningHours(restaurant.getOpeningHours()))
                .photos(parsePhotoUrls(restaurant.getPhotoUrls()))
                .reviews(new ArrayList<>()) // TODO: 從第三方 API 獲取評論
                .build();
    }
    
    private String extractFirstPhotoUrl(String photoUrls) {
        if (photoUrls == null || photoUrls.isEmpty()) return null;
        String[] urls = photoUrls.split(",");
        return urls.length > 0 ? urls[0].trim() : null;
    }
    
    private List<String> parsePhotoUrls(String photoUrls) {
        if (photoUrls == null || photoUrls.isEmpty()) return new ArrayList<>();
        return List.of(photoUrls.split(","));
    }
    
    private Map<String, String> parseOpeningHours(String openingHours) {
        Map<String, String> hours = new HashMap<>();
        if (openingHours == null || openingHours.isEmpty()) return hours;
        
        // TODO: 解析營業時間字串，這裡提供預設實作
        hours.put("monday", "11:00-21:30");
        hours.put("tuesday", "11:00-21:30");
        hours.put("wednesday", "11:00-21:30");
        hours.put("thursday", "11:00-21:30");
        hours.put("friday", "11:00-22:00");
        hours.put("saturday", "11:00-22:00");
        hours.put("sunday", "11:00-21:00");
        
        return hours;
    }
    
    private Map<String, Object> createSearchParams(RestaurantSearchRequest request) {
        Map<String, Object> params = new HashMap<>();
        params.put("types", request.getTypes());
        params.put("transport", request.getTransport());
        params.put("maxTime", request.getTime());
        return params;
    }
    
    @lombok.Data
    @lombok.Builder
    private static class DistanceAndTime {
        private Integer distance;
        private Integer travelTime;
    }
}