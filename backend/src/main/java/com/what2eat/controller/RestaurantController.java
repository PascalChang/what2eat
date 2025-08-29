package com.what2eat.controller;

import com.what2eat.dto.*;
import com.what2eat.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
@Validated
@Tag(name = "Restaurant", description = "餐廳相關 API")
public class RestaurantController {
    
    private final RestaurantService restaurantService;
    
    @Operation(summary = "搜尋餐廳", description = "根據位置、類型、交通方式等條件搜尋餐廳")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "搜尋成功",
            content = @Content(schema = @Schema(implementation = com.what2eat.dto.ApiResponse.class))),
        @ApiResponse(responseCode = "400", description = "請求參數錯誤"),
        @ApiResponse(responseCode = "500", description = "伺服器內部錯誤")
    })
    @GetMapping("/restaurants")
    public Mono<ResponseEntity<com.what2eat.dto.ApiResponse<Map<String, Object>>>> searchRestaurants(
            @Parameter(description = "餐廳類型列表", example = "chinese,japanese") @RequestParam(required = false) List<String> types,
            @Parameter(description = "交通方式", example = "driving") @RequestParam(required = false) String transport,
            @Parameter(description = "最大通行時間(分鐘)", example = "30") @RequestParam(required = false) Integer time,
            @Parameter(description = "使用者位置緯度", required = true) @RequestParam Double latitude,
            @Parameter(description = "使用者位置經度", required = true) @RequestParam Double longitude,
            @Parameter(description = "搜尋半徑(公尺)", example = "5000") @RequestParam(required = false) Integer radius,
            @Parameter(description = "結果數量限制", example = "20") @RequestParam(required = false) Integer limit,
            @Parameter(description = "排序方式", example = "distance") @RequestParam(required = false) String sort) {
        
        RestaurantSearchRequest request = RestaurantSearchRequest.builder()
                .types(types)
                .transport(transport)
                .time(time)
                .latitude(latitude)
                .longitude(longitude)
                .radius(radius)
                .limit(limit)
                .sort(sort)
                .build();
        
        return restaurantService.searchRestaurants(request)
                .map(result -> ResponseEntity.ok(com.what2eat.dto.ApiResponse.success(result, "搜尋成功")))
                .onErrorReturn(ResponseEntity.badRequest()
                        .body(com.what2eat.dto.ApiResponse.error("SEARCH_FAILED", "搜尋餐廳失敗")));
    }
    
    @Operation(summary = "取得餐廳詳細資訊", description = "根據餐廳ID取得詳細資訊")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "取得成功"),
        @ApiResponse(responseCode = "404", description = "找不到餐廳"),
        @ApiResponse(responseCode = "500", description = "伺服器內部錯誤")
    })
    @GetMapping("/restaurant/{id}")
    public Mono<ResponseEntity<com.what2eat.dto.ApiResponse<RestaurantDetailResponse>>> getRestaurantDetail(
            @Parameter(description = "餐廳ID", required = true) @PathVariable Long id,
            @Parameter(description = "使用者位置緯度") @RequestParam(required = false) Double userLatitude,
            @Parameter(description = "使用者位置經度") @RequestParam(required = false) Double userLongitude) {
        
        return restaurantService.getRestaurantDetail(id, userLatitude, userLongitude)
                .map(restaurant -> ResponseEntity.ok(com.what2eat.dto.ApiResponse.success(restaurant, "取得餐廳詳情成功")))
                .onErrorReturn(ResponseEntity.notFound().build());
    }
}