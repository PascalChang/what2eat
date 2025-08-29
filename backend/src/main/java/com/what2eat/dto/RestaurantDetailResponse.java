package com.what2eat.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantDetailResponse {
    
    private Long id;
    private String name;
    private String type;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal rating;
    private String phone;
    private String website;
    private Integer priceLevel;
    private Integer distance;
    private Integer travelTime;
    private Map<String, String> openingHours;
    private List<String> photos;
    private List<ReviewResponse> reviews;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReviewResponse {
        private Integer rating;
        private String text;
        private String author;
        private String time;
    }
}