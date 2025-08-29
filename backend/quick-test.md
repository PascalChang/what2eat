# What2Eat 後端快速測試指南

## ✅ 已修復的問題

1. **MySQL 連線** - 密碼 "00000" 正確
2. **缺少資料表** - Hibernate `ddl-auto: update` 會自動建立
3. **Repository 參數問題** - 簡化為 `findByTypeOrderByRating` 和 `countByType`
4. **範例資料** - 新增 8 家餐廳資料用於測試

## 🚀 啟動測試

### 1. 重新啟動應用程式
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 2. 檢查啟動日誌
看到以下訊息表示成功：
```
Hibernate: create table restaurants (...)  # 表示自動建立表格
Started What2EatApplication in X.XXX seconds  # 啟動成功
```

### 3. 基本健康檢查
```bash
curl http://localhost:8080/api/health
```

預期回應：
```json
{
  "success": true,
  "data": {
    "status": "UP",
    "timestamp": "2025-08-29T...",
    "service": "What2Eat Backend",
    "version": "1.0.0"
  },
  "message": "Service is healthy"
}
```

### 4. 測試餐廳搜尋 API
```bash
# 搜尋中餐
curl "http://localhost:8080/api/restaurants?latitude=25.0330&longitude=121.5654&type=chinese"

# 搜尋西餐  
curl "http://localhost:8080/api/restaurants?latitude=25.0330&longitude=121.5654&type=western"

# 搜尋全部類型
curl "http://localhost:8080/api/restaurants?latitude=25.0330&longitude=121.5654"
```

預期回應格式：
```json
{
  "success": true,
  "data": {
    "restaurants": [
      {
        "id": 1,
        "name": "海底撈",
        "type": "chinese",
        "rating": 4.6,
        "distance": 450
      }
    ],
    "totalCount": 3
  }
}
```

### 5. 測試單一餐廳詳情
```bash
curl "http://localhost:8080/api/restaurant/1"
```

### 6. 檢查 Swagger 文件
開啟瀏覽器：http://localhost:8080/swagger-ui.html

## 🔍 資料庫驗證

連線到 MySQL 檢查資料：
```sql
USE what2eat;
SHOW TABLES;
SELECT * FROM restaurants;
```

應該看到：
- 3 個表格：restaurants, user_preferences, search_logs
- 8 筆餐廳資料

## ❌ 如果還有問題

檢查日誌中的錯誤訊息，常見問題：
1. **Port 8080 被佔用** - 改用其他 port 或關閉佔用程序
2. **MySQL 服務未啟動** - 啟動 MySQL 服務
3. **編譯錯誤** - 執行 `mvn clean compile` 檢查

## 🎯 成功標準

✅ 應用程式啟動無錯誤
✅ 健康檢查回應正常  
✅ 餐廳搜尋 API 返回資料
✅ Swagger 文件可以訪問
✅ 資料庫包含範例資料

如果所有測試通過，恭喜！What2Eat 後端服務已成功運行！