# 你要吃什麼 (what2eat)

![兔子 Logo](./logo.png)  
專案 Logo 想法：一隻可愛的兔子

## 🌟 專案概述

**目標**：快速推薦附近餐廳，依交通方式、可接受時間與餐飲類型過濾，並可一鍵導航。

- 支援交通方式：走路 / 騎車 / 開車
- 可設定最多願意花費的交通時間（預設 10 分鐘）
- 選擇餐飲類型：中、西、日、韓、素食、甜點、飲品
- 快速篩選附近餐廳
- 點擊餐廳可開啟 Google Maps 或手機導航 App

---

## 🧭 使用者故事

1. 作為使用者，我可以選擇交通方式，系統會根據交通方式計算到餐廳的時間。  
2. 作為使用者，我可以設定可接受的交通時間，系統會篩選符合條件的餐廳。  
3. 作為使用者，我可以選擇餐飲類型，系統會推薦符合偏好的餐廳。  
4. 作為使用者，我希望系統能快速篩選出附近餐廳，並排序距離、評分、熱門程度。  
5. 作為使用者，我希望點擊餐廳後可以一鍵開啟 Google Maps 或手機導航 App。

---

## 🏗 系統架構

### 前端 (Vue 3 + RWD)

- 框架：Vue 3 + Vue Router + Pinia
- RWD，支援手機 / 平板 / 桌面
- 主要頁面：
  - 首頁：交通方式、時間、餐飲類型選擇
  - 餐廳列表頁：快速篩選結果，排序距離 / 評分 / 熱門程度
  - 餐廳詳細頁：餐廳資訊 + 導航按鈕
- 主要組件：
  - `TransportSelector`
  - `TimeSelector`
  - `FoodTypeSelector`
  - `FoodTypeSelector`
  - `RestaurantCard`
  - `RestaurantList`
  - `MapNavigatorButton`

### 後端 (Java + Spring Boot)

- 框架：Spring Boot + Spring Web + Spring Data JPA
- 資料庫：PostgreSQL / MySQL
- 主要 API：
  - `GET /restaurants?type=&transport=&time=`：回傳附近餐廳列表
  - `GET /restaurant/{id}`：回傳單一餐廳詳細資訊
- 第三方 API 串接：
  - Google Maps Places / Distance Matrix
  - Foursquare / Yelp（選用）
- 過濾邏輯：
  - 過濾超過設定交通時間的餐廳
  - 餐廳類型篩選
  - 排序：距離 → 評分 → 熱門程度

### 部署

- 前端：Netlify / Vercel
- 後端：Docker + GCP / AWS
- 安全性：API Key 保護於後端
- 導航：前端開啟 Google Maps 或手機導航 App

---

## 💻 前端實作狀態

### ✅ 已完成功能

- ✅ Vue 3 + Vite + TypeScript 專案架構
- ✅ Vue Router 路由配置
- ✅ Pinia 狀態管理設置
- ✅ Tailwind CSS 響應式設計框架
- ✅ 三個主要頁面：首頁、餐廳列表、餐廳詳情
- ✅ 核心組件實作：
  - `TransportSelector` - 交通方式選擇
  - `TimeSelector` - 時間範圍選擇
  - `FoodTypeSelector` - 餐飲類型選擇
  - `RestaurantCard` - 餐廳卡片展示
  - `RestaurantList` - 餐廳列表容器
  - `MapNavigatorButton` - 導航功能按鈕
- ✅ API 服務結構（待後續實作）
- ✅ Mock 資料展示功能

### 🔄 後續待實作

- [ ] 後端 API 整合（待 API 文件提供）
- [ ] 真實地圖服務串接
- [ ] 圖片資源優化
- [ ] 效能優化和 PWA 支持

### 📱 已支持功能

- **RWD 響應式設計** - 支援手機/平板/桌面
- **智慧導航** - 自動偵測設備開啟對應地圖 App
- **即時篩選** - 根據交通方式和時間動態篩選
- **多排序模式** - 距離/評分/熱門程度排序

### 🚀 開發指令

```bash
# 安裝依賴
npm install

# 開發模式
npm run dev

# 建構部署
npm run build
```

---

## ⚙️ 後端開發提示 (Claude Prompt)

