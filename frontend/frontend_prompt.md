你是一名 Vue 3 前端工程師，請依照以下需求設計並產出前端程式碼與組件架構：

專案名稱：「你要吃什麼」(what2eat)
Logo：可愛兔子

需求：
1. 框架：Vue 3 + Vue Router + Pinia
2. RWD，手機 / 平板 / 桌面皆可使用
3. 主要頁面：
   - 首頁：選擇交通方式、可接受時間、餐飲類型
   - 餐廳列表頁：快速篩選結果，排序距離 / 評分 / 熱門程度
   - 餐廳詳細頁：顯示餐廳名稱、地址、評分、距離，提供導航按鈕
4. 組件設計：
   - TransportSelector, TimeSelector, FoodTypeSelector, RestaurantCard, RestaurantList, MapNavigatorButton
5. 串接後端 API：
   - GET /restaurants
   - GET /restaurant/{id}
6. 點擊餐廳可開啟 Google Maps 或手機預設導航 App
7. 提供 RWD 範例樣式與版面設計
8. 提供 Vue 組件範例與頁面範例
