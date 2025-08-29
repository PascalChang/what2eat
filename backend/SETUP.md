# What2Eat Backend Setup Guide

## 1. 資料庫設置

### 安裝 MySQL
確保您已安裝 MySQL 8.0+ 並在 127.0.0.1:3306 運行

### 建立資料庫和表
執行以下命令建立資料庫：

```bash
mysql -u root -p < init-database.sql
```

或者手動執行：
```sql
mysql -u root -p
mysql> source init-database.sql
```

## 2. 專案配置

### 使用開發環境配置
應用程式已配置使用：
- 資料庫：127.0.0.1:3306/what2eat
- 帳號：root/00000

### API Keys 設置（可選）
編輯 `application-dev.yml` 添加第三方 API Keys：

```yaml
api:
  google:
    maps:
      api-key: your-google-maps-api-key
  foursquare:
    api-key: your-foursquare-api-key
  yelp:
    api-key: your-yelp-api-key
```

## 3. 啟動應用程式

### 使用 Maven 啟動
```bash
# 開發環境
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# 或使用預設配置
mvn spring-boot:run
```

### 使用 IDE 啟動
在您的 IDE 中：
1. 開啟 `What2EatApplication.java`
2. 設置 Active Profile 為 `dev`
3. 執行 main 方法

## 4. 驗證安裝

應用程式啟動後，訪問：

- **API 文件**: http://localhost:8080/swagger-ui.html
- **健康檢查**: http://localhost:8080/actuator/health（如有配置）

### 測試 API
```bash
# 搜尋餐廳
curl "http://localhost:8080/api/restaurants?latitude=25.0330&longitude=121.5654&type=chinese"

# 取得餐廳詳情
curl "http://localhost:8080/api/restaurant/1"
```

## 5. 開發模式

### 自動更新表結構
開發環境設置為 `ddl-auto: update`，會自動更新資料庫表結構。

### 查看 SQL 語句
開發環境已啟用 SQL 日誌，可在控制台看到執行的 SQL。

### 熱重載
使用 Spring Boot DevTools 可以實現代碼熱重載：

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

## 常見問題

### 連線失敗
1. 確認 MySQL 服務已啟動
2. 確認 root 密碼為 '00000'
3. 檢查防火牆設置

### 表不存在
執行 `init-database.sql` 建立表結構

### API Key 警告
第三方 API Keys 為空時會有警告，但不影響本地開發