package com.what2eat.controller;

import com.what2eat.dto.ApiResponse;
import com.what2eat.entity.UserPreference;
import com.what2eat.service.UserPreferenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "User Preference", description = "使用者偏好設定 API")
public class UserPreferenceController {
    
    private final UserPreferenceService userPreferenceService;
    
    @Operation(summary = "取得使用者偏好設定", description = "根據使用者ID取得偏好設定")
    @GetMapping("/{userId}/preferences")
    public ResponseEntity<ApiResponse<UserPreference>> getUserPreferences(
            @Parameter(description = "使用者ID", required = true) @PathVariable String userId) {
        
        Optional<UserPreference> preferences = userPreferenceService.getUserPreferences(userId);
        
        if (preferences.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(preferences.get(), "取得偏好設定成功"));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @Operation(summary = "更新使用者偏好設定", description = "更新或建立使用者偏好設定")
    @PutMapping("/{userId}/preferences")
    public ResponseEntity<ApiResponse<UserPreference>> updateUserPreferences(
            @Parameter(description = "使用者ID", required = true) @PathVariable String userId,
            @RequestBody Map<String, Object> preferences) {
        
        try {
            @SuppressWarnings("unchecked")
            List<String> preferredTypes = (List<String>) preferences.get("preferredTypes");
            Integer maxTravelTime = (Integer) preferences.get("maxTravelTime");
            String transportMode = (String) preferences.get("transportMode");
            Double currentLatitude = null;
            Double currentLongitude = null;
            
            if (preferences.get("currentLatitude") != null) {
                currentLatitude = ((Number) preferences.get("currentLatitude")).doubleValue();
            }
            if (preferences.get("currentLongitude") != null) {
                currentLongitude = ((Number) preferences.get("currentLongitude")).doubleValue();
            }
            
            UserPreference savedPreferences = userPreferenceService.saveUserPreferences(
                    userId, preferredTypes, maxTravelTime, transportMode, 
                    currentLatitude, currentLongitude);
            
            return ResponseEntity.ok(ApiResponse.success(savedPreferences, "偏好設定更新成功"));
            
        } catch (Exception e) {
            log.error("Failed to update user preferences: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("UPDATE_FAILED", "更新偏好設定失敗"));
        }
    }
    
    @Operation(summary = "刪除使用者偏好設定", description = "刪除指定使用者的偏好設定")
    @DeleteMapping("/{userId}/preferences")
    public ResponseEntity<ApiResponse<Void>> deleteUserPreferences(
            @Parameter(description = "使用者ID", required = true) @PathVariable String userId) {
        
        try {
            userPreferenceService.deleteUserPreferences(userId);
            return ResponseEntity.ok(ApiResponse.success(null, "偏好設定刪除成功"));
        } catch (Exception e) {
            log.error("Failed to delete user preferences: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("DELETE_FAILED", "刪除偏好設定失敗"));
        }
    }
}