# 修復缺少資料表問題

## 問題診斷
✅ **資料庫連線成功** - 密碼 "00000" 正確
❌ **缺少資料表** - `restaurants` 表不存在

## 解決方案

### 方案一：自動建立表格（推薦）
已經修改 `application.yml` 設定：
```yaml
jpa:
  hibernate:
    ddl-auto: update  # 從 validate 改為 update
```

**現在重新啟動應用程式**，Hibernate 會自動建立所需的表格。

### 方案二：手動執行 SQL
如果偏好手動控制：

```bash
mysql -u root -p
```
然後輸入密碼 `00000`，執行：
```sql
source create-tables-only.sql
```

或者：
```bash
mysql -u root -p what2eat < create-tables-only.sql
```

## 驗證修復

重新啟動應用程式：
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

如果看到以下日誌表示成功：
```
Started What2EatApplication in X.XXX seconds
```

## 測試連線
```bash
curl http://localhost:8080/api/health
```

預期回應：
```json
{
  "success": true,
  "data": {
    "status": "UP",
    "service": "What2Eat Backend"
  }
}
```

## 檢查資料表是否建立
```sql
USE what2eat;
SHOW TABLES;
DESCRIBE restaurants;
```

應該看到：
- restaurants
- user_preferences  
- search_logs