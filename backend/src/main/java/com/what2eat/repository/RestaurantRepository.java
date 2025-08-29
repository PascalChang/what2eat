package com.what2eat.repository;

import com.what2eat.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    
    List<Restaurant> findByTypeIgnoreCase(String type);
    
    List<Restaurant> findByTypeIgnoreCaseOrderByRatingDesc(String type);
    
    Optional<Restaurant> findByExternalIdAndSource(String externalId, String source);
    
    @Query("SELECT r FROM Restaurant r WHERE r.type IN :types ORDER BY r.rating DESC")
    List<Restaurant> findByTypesOrderByRating(@Param("types") List<String> types);
    
    @Query("SELECT COUNT(r) FROM Restaurant r WHERE r.type IN :types")
    Long countByTypes(@Param("types") List<String> types);
    
    @Query("SELECT r FROM Restaurant r ORDER BY r.rating DESC")
    List<Restaurant> findAllOrderByRating();
    
    @Query("SELECT COUNT(r) FROM Restaurant r")
    Long countAll();
    
    @Query(value = """
            SELECT (6371 * acos(cos(radians(:userLat)) * 
                   cos(radians(r.latitude)) * cos(radians(r.longitude) - radians(:userLon)) + 
                   sin(radians(:userLat)) * sin(radians(r.latitude)))) AS distance 
            FROM restaurants r 
            WHERE r.id = :restaurantId
            """, nativeQuery = true)
    Double calculateDistanceToRestaurant(
            @Param("restaurantId") Long restaurantId,
            @Param("userLat") BigDecimal userLatitude,
            @Param("userLon") BigDecimal userLongitude
    );
}