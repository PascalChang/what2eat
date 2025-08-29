package com.what2eat.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import jakarta.validation.constraints.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantSearchRequest {
    
    private List<String> types;
    
    private String transport;
    
    @Min(value = 1, message = "時間必須大於 0")
    @Max(value = 120, message = "時間不能超過 120 分鐘")
    private Integer time;
    
    @NotNull(message = "經度為必填項目")
    @DecimalMin(value = "-90.0", message = "經度範圍錯誤")
    @DecimalMax(value = "90.0", message = "經度範圍錯誤")
    private Double latitude;
    
    @NotNull(message = "緯度為必填項目")
    @DecimalMin(value = "-180.0", message = "緯度範圍錯誤")
    @DecimalMax(value = "180.0", message = "緯度範圍錯誤")
    private Double longitude;
    
    @Min(value = 100, message = "搜尋半徑最少 100 公尺")
    @Max(value = 20000, message = "搜尋半徑最多 20000 公尺")
    private Integer radius = 5000;
    
    @Min(value = 1, message = "結果數量最少 1")
    @Max(value = 50, message = "結果數量最多 50")
    private Integer limit = 20;
    
    private String sort = "distance";
}