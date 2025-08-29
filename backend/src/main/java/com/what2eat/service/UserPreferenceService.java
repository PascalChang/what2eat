package com.what2eat.service;

import com.what2eat.entity.UserPreference;
import com.what2eat.repository.UserPreferenceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserPreferenceService {
    
    private final UserPreferenceRepository userPreferenceRepository;
    
    public Optional<UserPreference> getUserPreferences(String userId) {
        return userPreferenceRepository.findByUserId(userId);
    }
    
    public UserPreference saveUserPreferences(String userId, List<String> preferredTypes, 
                                            Integer maxTravelTime, String transportMode,
                                            Double latitude, Double longitude) {
        
        Optional<UserPreference> existingPreference = userPreferenceRepository.findByUserId(userId);
        
        UserPreference preference;
        if (existingPreference.isPresent()) {
            preference = existingPreference.get();
        } else {
            preference = UserPreference.builder()
                    .userId(userId)
                    .build();
        }
        
        preference.setPreferredTypes(String.join(",", preferredTypes));
        preference.setMaxTravelTime(maxTravelTime != null ? maxTravelTime : 30);
        preference.setTransportMode(transportMode != null ? transportMode : "driving");
        
        if (latitude != null) {
            preference.setCurrentLatitude(BigDecimal.valueOf(latitude));
        }
        if (longitude != null) {
            preference.setCurrentLongitude(BigDecimal.valueOf(longitude));
        }
        
        return userPreferenceRepository.save(preference);
    }
    
    public void deleteUserPreferences(String userId) {
        userPreferenceRepository.deleteByUserId(userId);
    }
    
    public List<String> getPreferredRestaurantTypes(String userId) {
        return getUserPreferences(userId)
                .map(pref -> List.of(pref.getPreferredTypes().split(",")))
                .orElse(List.of());
    }
}