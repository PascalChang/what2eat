# What2Eat Backend Service

「你要吃什麼」餐廳推薦系統後端服務

## 專案概述

What2Eat 是一個基於位置的餐廳推薦系統，整合多個第三方 API 提供智慧餐廳搜尋功能。

### 主要功能

- 🔍 基於位置的餐廳搜尋
- 🚗 多種交通方式的時間計算
- 📊 餐廳類型過濾與排序
- 👤 使用者偏好設定
- 🌐 第三方 API 整合 (Google Maps, Foursquare, Yelp)

## 技術棧

- **Java 17**
- **Spring Boot 3.2.0**
- **MySQL 8.0**
- **Maven 3.6+**
- **Swagger/OpenAPI 3**

## 快速開始

### 環境需求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 資料庫設置

1. 建立資料庫：
```sql
CREATE DATABASE what2eat CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 執行資料庫結構建立：
```bash
mysql -u root -p what2eat < database_schema.sql
```

### 應用程式設定

1. 複製並配置環境變數：
```bash
cp src/main/resources/application.yml src/main/resources/application-local.yml
```

2. 設定資料庫連線和 API Keys：
```yaml
spring:
  datasource:
    username: your_db_username
    password: your_db_password

api:
  google:
    maps:
      api-key: your_google_maps_api_key
  foursquare:
    api-key: your_foursquare_api_key
  yelp:
    api-key: your_yelp_api_key
```

### 啟動應用程式

```bash
mvn spring-boot:run
```

應用程式將在 `http://localhost:8080` 啟動

## API 文件

啟動後可訪問以下端點：

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

## 主要 API 端點

### 餐廳搜尋

```http
GET /api/restaurants?latitude=25.0574&longitude=121.5278&type=chinese&transport=driving&time=30
```

### 餐廳詳細資訊

```http
GET /api/restaurant/{id}?userLatitude=25.0574&userLongitude=121.5278
```

### 使用者偏好設定

```http
GET /api/user/{userId}/preferences
PUT /api/user/{userId}/preferences
DELETE /api/user/{userId}/preferences
```

## 專案結構

```
src/main/java/com/what2eat/
├── config/           # 配置類
├── controller/       # REST 控制器
├── dto/             # 資料傳輸物件
├── entity/          # JPA 實體類
├── exception/       # 例外處理
├── repository/      # 資料存取層
├── service/         # 業務邏輯層
│   └── external/    # 第三方 API 服務
└── What2EatApplication.java
```

## 測試

執行單元測試：
```bash
mvn test
```

執行整合測試：
```bash
mvn verify
```

## 第三方 API 整合

### Google Maps API

- **Places API**: 餐廳基本資訊搜尋
- **Distance Matrix API**: 距離與時間計算
- **Place Details API**: 餐廳詳細資訊

### Foursquare API

- **Places Search**: 餐廳搜尋
- **Venue Details**: 餐廳詳細資訊

### Yelp Fusion API

- **Business Search**: 餐廳搜尋
- **Business Details**: 餐廳詳細資訊
- **Reviews**: 餐廳評論

## 部署

### Docker 部署

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/what2eat-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

### 生產環境配置

建議在生產環境中：

1. 使用外部配置管理 (如 AWS Parameter Store)
2. 啟用 HTTPS
3. 配置適當的日誌級別
4. 設定健康檢查端點
5. 使用連線池優化資料庫連線

## 授權

MIT License

---

