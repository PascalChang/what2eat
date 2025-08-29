# What2Eat API 規格文件

## API 端點

### 1. 取得餐廳列表
**GET** `/api/restaurants`

#### 查詢參數
- `types` (String[], optional): 餐廳類型列表，逗號分隔 (e.g., "chinese,japanese,korean")，不提供則搜尋所有類型
- `transport` (String, optional): 交通方式 ("driving", "walking", "transit")
- `time` (Integer, optional): 最大通行時間 (分鐘)
- `latitude` (Double, required): 使用者位置緯度
- `longitude` (Double, required): 使用者位置經度
- `radius` (Integer, optional): 搜尋半徑 (公尺，預設: 5000)
- `limit` (Integer, optional): 返回結果數量限制 (預設: 20)
- `sort` (String, optional): 排序方式 ("distance", "rating", "popularity") (預設: "distance")

#### 回應範例
```json
{
  "success": true,
  "data": {
    "restaurants": [
      {
        "id": 1,
        "name": "美味中餐廳",
        "type": "chinese",
        "address": "台北市中山區民生東路一段100號",
        "latitude": 25.0574,
        "longitude": 121.5278,
        "rating": 4.5,
        "distance": 850,
        "travelTime": 12,
        "priceLevel": 2,
        "photoUrl": "https://example.com/photo.jpg",
        "isOpen": true
      }
    ],
    "totalCount": 15,
    "searchParams": {
      "types": ["chinese", "japanese"],
      "transport": "driving",
      "maxTime": 30
    }
  },
  "message": "搜尋成功",
  "timestamp": "2025-08-29T10:30:00Z"
}
```

### 2. 取得單一餐廳詳細資訊
**GET** `/api/restaurant/{id}`

#### 路徑參數
- `id` (Long, required): 餐廳 ID

#### 查詢參數
- `userLatitude` (Double, optional): 使用者位置緯度 (用於計算距離)
- `userLongitude` (Double, optional): 使用者位置經度 (用於計算距離)

#### 回應範例
```json
{
  "success": true,
  "data": {
    "id": 1,
    "name": "美味中餐廳",
    "type": "chinese",
    "address": "台北市中山區民生東路一段100號",
    "latitude": 25.0574,
    "longitude": 121.5278,
    "rating": 4.5,
    "phone": "+886-2-2511-1234",
    "website": "https://example-restaurant.com",
    "priceLevel": 2,
    "distance": 850,
    "travelTime": 12,
    "openingHours": {
      "monday": "11:00-21:30",
      "tuesday": "11:00-21:30",
      "wednesday": "11:00-21:30",
      "thursday": "11:00-21:30",
      "friday": "11:00-22:00",
      "saturday": "11:00-22:00",
      "sunday": "11:00-21:00"
    },
    "photos": [
      "https://example.com/photo1.jpg",
      "https://example.com/photo2.jpg"
    ],
    "reviews": [
      {
        "rating": 5,
        "text": "食物很棒，服務親切！",
        "author": "Google User",
        "time": "2025-08-20"
      }
    ]
  },
  "message": "取得餐廳詳情成功",
  "timestamp": "2025-08-29T10:30:00Z"
}
```

### 3. 系統健康檢查
**GET** `/api/health`

#### 回應範例
```json
{
  "success": true,
  "data": {
    "status": "UP",
    "timestamp": "2025-08-29T10:30:00Z",
    "service": "What2Eat Backend",
    "version": "1.0.0"
  },
  "message": "Service is healthy"
}
```

### 4. 使用者偏好設定
**GET** `/api/user/{userId}/preferences`
**PUT** `/api/user/{userId}/preferences`

#### 請求/回應範例 (PUT)
```json
{
  "preferredTypes": ["chinese", "japanese", "italian"],
  "maxTravelTime": 30,
  "transportMode": "driving",
  "currentLatitude": 25.0574,
  "currentLongitude": 121.5278
}
```

## 錯誤回應格式
```json
{
  "success": false,
  "error": {
    "code": "INVALID_PARAMS",
    "message": "經緯度參數為必填項目",
    "details": {
      "field": "latitude",
      "reason": "缺少必要參數"
    }
  },
  "timestamp": "2025-08-29T10:30:00Z"
}
```

## 狀態碼
- `200`: 成功
- `400`: 請求參數錯誤
- `404`: 找不到資源
- `500`: 伺服器內部錯誤
- `503`: 第三方服務不可用