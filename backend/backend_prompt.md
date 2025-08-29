你是一名 Java + Spring Boot 後端工程師，請依照以下需求設計並產出後端 API 與資料結構：

專案名稱：「你要吃什麼」(what2eat)

需求：
1. 提供 API：
    - GET /restaurants?type=&transport=&time=
        - 回傳符合條件的餐廳列表（名稱、類型、距離、評分、地址）
    - GET /restaurant/{id}
        - 回傳單一餐廳詳細資訊
2. 串接第三方 API：
    - Google Maps Places / Distance Matrix
    - Foursquare 或 Yelp（可選）
3. 過濾邏輯：
    - 計算到達距離/時間，過濾超過設定時間的餐廳
    - 餐廳類型過濾
    - 排序：距離 → 評分 → 熱門程度
4. 資料庫設計：
    - 餐廳表：id, name, type, address, latitude, longitude, rating, source
    - 使用者設定表：id, user_id, preferred_types, max_travel_time, transport_mode
5. API Key 不公開給前端
6. 提供 Swagger / OpenAPI 文件，方便前端串接
7. 提供單元測試範例，確保 API 正確

請依據以上需求：
1. 設計後端 API 規格
2. 設計資料表結構
3. 設計服務層邏輯（Service / Repository）
4. 提供範例回傳 JSON
