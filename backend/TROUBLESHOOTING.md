# What2Eat Backend 故障排除指南

## 常見啟動問題與解決方案

### 1. 資料庫連線問題

#### 錯誤訊息：
```
Communications link failure
```

#### 解決方案：
1. 確認 MySQL 服務已啟動：
   ```bash
   # Windows
   net start mysql
   
   # 或檢查服務狀態
   sc query mysql
   ```

2. 確認連線資訊正確：
   - 主機：127.0.0.1
   - 端口：3306  
   - 帳號：root
   - 密碼：00000

3. 測試連線：
   ```bash
   mysql -u root -p -h 127.0.0.1 -P 3306
   ```

### 2. 資料庫不存在

#### 錯誤訊息：
```
Unknown database 'what2eat'
```

#### 解決方案：
```bash
mysql -u root -p < init-database.sql
```

### 3. Maven 依賴問題

#### 錯誤訊息：
```
Could not resolve dependencies
```

#### 解決方案：
```bash
mvn clean install -U
```

### 4. Java 版本問題

#### 錯誤訊息：
```
Unsupported class file major version
```

#### 解決方案：
確認使用 Java 17：
```bash
java -version
javac -version
```

### 5. Port 佔用問題

#### 錯誤訊息：
```
Port 8080 is already in use
```

#### 解決方案：
1. 查找佔用程序：
   ```bash
   netstat -ano | findstr :8080
   ```

2. 終止程序或更改端口：
   ```yaml
   # application.yml
   server:
     port: 8081
   ```

### 6. Lombok 註解不生效

#### 錯誤訊息：
```
Cannot resolve symbol 'builder'
```

#### 解決方案：
1. IDE 安裝 Lombok 插件
2. 啟用 Annotation Processing
3. 重新建置專案：
   ```bash
   mvn clean compile
   ```

## 測試應用程式

### 1. 健康檢查
```bash
curl http://localhost:8080/api/health
```

### 2. 搜尋餐廳（使用範例資料）
```bash
curl "http://localhost:8080/api/restaurants?latitude=25.0330&longitude=121.5654&type=chinese"
```

### 3. 查看 API 文件
瀏覽器開啟：http://localhost:8080/swagger-ui.html

## 日誌檢查

### 開發環境日誌位置：
- 控制台輸出
- 可設定日誌檔案：
  ```yaml
  logging:
    file:
      name: logs/what2eat.log
  ```

### 重要日誌關鍵字：
- `Started What2EatApplication` - 應用程式啟動成功
- `HikariPool-1 - Start completed` - 資料庫連線池啟動成功
- `ERROR` - 錯誤訊息
- `Tomcat started on port(s): 8080` - Web 伺服器啟動成功

## 除錯模式

### 啟用除錯模式：
```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

### IDE 連線除錯：
- Host: localhost  
- Port: 5005

## 效能調優

### JVM 參數建議：
```bash
-Xms512m -Xmx1024m -XX:+UseG1GC
```

### 資料庫連線池調整：
```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
```

## 聯絡支援

如果問題仍未解決，請提供以下資訊：
1. 完整錯誤堆疊追蹤
2. application.yml 配置（隱藏敏感資訊）
3. 系統環境資訊（OS、Java、MySQL 版本）
4. 啟動日誌