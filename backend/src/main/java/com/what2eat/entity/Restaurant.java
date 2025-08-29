package com.what2eat.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "restaurants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, length = 100)
    private String type;
    
    @Column(nullable = false, length = 500)
    private String address;
    
    @Column(nullable = false, precision = 10, scale = 8)
    private BigDecimal latitude;
    
    @Column(nullable = false, precision = 11, scale = 8)
    private BigDecimal longitude;
    
    @Column(precision = 3, scale = 2)
    private BigDecimal rating;
    
    @Column(nullable = false, length = 50)
    private String source;
    
    @Column(name = "external_id")
    private String externalId;
    
    private String phone;
    
    private String website;
    
    @Column(name = "price_level")
    private Integer priceLevel;
    
    @Column(name = "opening_hours", columnDefinition = "TEXT")
    private String openingHours;
    
    @Column(name = "photo_urls", columnDefinition = "TEXT")
    private String photoUrls;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}