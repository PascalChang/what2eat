-- What2Eat 測試資料 DDL
-- 執行前請確認已建立資料庫 what2eat

USE what2eat;

-- 清空現有資料 (謹慎使用)
-- DELETE FROM search_logs;
-- DELETE FROM user_preferences;
-- DELETE FROM restaurants;

-- 插入測試餐廳資料 (台北市區)
INSERT INTO restaurants (name, type, address, latitude, longitude, rating, source, external_id, phone, website, price_level, opening_hours, photo_urls, created_at, updated_at) VALUES
-- 中式餐廳
('鼎泰豐信義店', 'chinese', '台北市信義區松仁路28號B3', 25.0364, 121.5687, 4.5, 'manual', 'dtf-xinyi-001', '02-8101-7799', 'https://www.dintaifung.com.tw', 3, '11:30-21:30', 'https://example.com/photos/dtf1.jpg,https://example.com/photos/dtf2.jpg', NOW(), NOW()),
('海底撈台北101店', 'chinese', '台北市信義區市府路45號12F', 25.0320, 121.5654, 4.6, 'manual', 'hdl-101-001', '02-8780-3663', 'https://www.haidilao.com.tw', 3, '11:00-02:00', 'https://example.com/photos/hdl1.jpg', NOW(), NOW()),
('添好運台北車站店', 'chinese', '台北市中正區北平西路3號2F', 25.0478, 121.5170, 4.0, 'manual', 'thw-main-001', '02-2361-2233', '', 2, '10:00-22:00', '', NOW(), NOW()),
('欣葉日本料理', 'japanese', '台北市中山區南京東路二段206號', 25.0525, 121.5347, 4.3, 'manual', 'shinye-001', '02-2567-4892', 'https://www.shinye.com.tw', 4, '11:30-14:30,17:30-21:30', 'https://example.com/photos/shinye1.jpg', NOW(), NOW()),

-- 西式餐廳
('樂子餐廳THE DINER', 'western', '台北市大安區復興南路一段107巷5弄15號', 25.0420, 121.5435, 4.4, 'manual', 'diner-001', '02-2711-8915', 'https://www.thediner.com.tw', 3, '11:30-21:00', 'https://example.com/photos/diner1.jpg,https://example.com/photos/diner2.jpg', NOW(), NOW()),
('王品牛排台北南京店', 'western', '台北市中山區南京東路三段219號2F', 25.0521, 121.5441, 4.1, 'manual', 'wp-nanjing-001', '02-2712-8901', 'https://www.wangsteak.com.tw', 4, '11:30-14:00,17:30-22:00', 'https://example.com/photos/wp1.jpg', NOW(), NOW()),
('Buttermilk 美式餐廳', 'american', '台北市大安區忠孝東路四段216巷27弄18號', 25.0417, 121.5569, 4.2, 'manual', 'buttermilk-001', '02-2776-1121', 'https://www.buttermilk.com.tw', 3, '11:00-22:00', 'https://example.com/photos/butter1.jpg', NOW(), NOW()),

-- 日式餐廳
('一蘭拉麵台灣1號店', 'japanese', '台北市中正區重慶南路一段10號2F', 25.0454, 121.5081, 4.1, 'manual', 'ichiran-001', '02-2388-0326', 'https://ichiran.com.tw', 2, '11:00-23:30', 'https://example.com/photos/ichiran1.jpg', NOW(), NOW()),
('壽司郎台北車站店', 'japanese', '台北市中正區忠孝西路一段38號B1', 25.0465, 121.5156, 4.0, 'manual', 'sushiro-001', '02-2388-1263', 'https://www.sushiro.com.tw', 2, '11:00-22:00', '', NOW(), NOW()),
('鳥貴族信義店', 'japanese', '台北市信義區松壽路12號6F', 25.0356, 121.5645, 3.9, 'manual', 'torikizoku-001', '02-8780-1234', 'https://www.torikizoku.com.tw', 2, '17:00-01:00', 'https://example.com/photos/tori1.jpg', NOW(), NOW()),

-- 台式餐廳
('春水堂復興店', 'taiwanese', '台北市大安區復興南路一段107巷5弄18號', 25.0424, 121.5440, 4.2, 'manual', 'cwt-fuxing-001', '02-2778-3000', 'https://www.chunshuitang.com.tw', 2, '10:00-22:00', 'https://example.com/photos/cwt1.jpg', NOW(), NOW()),
('永康牛肉麵', 'taiwanese', '台北市大安區金山南路二段31巷17號', 25.0257, 121.5281, 4.3, 'manual', 'yongkang-001', '02-2351-1051', '', 2, '11:30-15:30,17:00-20:30', 'https://example.com/photos/beef1.jpg', NOW(), NOW()),
('阿宗麵線西門店', 'taiwanese', '台北市萬華區峨眉街8-1號', 25.0425, 121.5067, 3.8, 'manual', 'azhong-001', '', '', 1, '10:30-22:30', '', NOW(), NOW()),

-- 韓式餐廳
('八色烤肉台北車站店', 'korean', '台北市中正區忠孝西路一段38號13F', 25.0465, 121.5156, 4.0, 'manual', 'palsaik-001', '02-2388-9999', 'https://palsaik.com.tw', 3, '11:30-22:00', 'https://example.com/photos/korean1.jpg', NOW(), NOW()),
('姜虎東白丁烤肉台北店', 'korean', '台北市信義區松仁路28號B2', 25.0364, 121.5687, 4.2, 'manual', 'jangho-001', '02-8101-0588', '', 3, '11:30-22:00', 'https://example.com/photos/jang1.jpg', NOW(), NOW()),

-- 快餐/美式
('麥當勞忠孝店', 'american', '台北市大安區忠孝東路四段181號', 25.0417, 121.5569, 3.8, 'manual', 'mcd-zhongxiao', '02-2776-5432', 'https://www.mcdonalds.com.tw', 1, '06:00-24:00', '', NOW(), NOW()),
('肯德基台北車站店', 'american', '台北市中正區忠孝西路一段38號B1', 25.0465, 121.5156, 3.7, 'manual', 'kfc-main-001', '02-2388-7788', 'https://www.kfcclub.com.tw', 1, '07:00-23:00', 'https://example.com/photos/kfc1.jpg', NOW(), NOW()),

-- 素食餐廳
('寬心園精緻蔬食', 'vegetarian', '台北市大安區復興南路一段107巷5弄19號', 25.0422, 121.5437, 4.3, 'manual', 'kuanxin-001', '02-2778-5566', 'https://www.kuanxin.com.tw', 3, '11:30-14:30,17:30-21:30', 'https://example.com/photos/vege1.jpg', NOW(), NOW()),
('果然匯蔬食餐廳', 'vegetarian', '台北市信義區松壽路11號6F', 25.0358, 121.5647, 4.1, 'manual', 'goranhui-001', '02-8780-5678', 'https://www.goranhui.com.tw', 3, '11:30-15:00,17:30-21:30', '', NOW(), NOW());

-- 插入測試使用者偏好資料
INSERT INTO user_preferences (user_id, preferred_types, max_travel_time, transport_mode, current_latitude, current_longitude, created_at, updated_at) VALUES
('test_user_001', 'chinese,japanese,korean', 20, 'driving', 25.0330, 121.5654, NOW(), NOW()),
('test_user_002', 'western,american', 15, 'walking', 25.0420, 121.5435, NOW(), NOW()),
('test_user_003', 'taiwanese,vegetarian', 30, 'transit', 25.0257, 121.5281, NOW(), NOW()),
('test_user_004', 'japanese,korean', 25, 'driving', 25.0465, 121.5156, NOW(), NOW()),
('test_user_005', 'chinese,western,taiwanese', 35, 'driving', 25.0364, 121.5687, NOW(), NOW());

-- 插入測試搜尋記錄資料
INSERT INTO search_logs (user_id, search_params, results_count, search_time) VALUES
('test_user_001', '{"type": "chinese", "latitude": 25.0330, "longitude": 121.5654, "radius": 2000}', 3, NOW() - INTERVAL 1 HOUR),
('test_user_001', '{"type": "japanese", "latitude": 25.0330, "longitude": 121.5654, "radius": 1500}', 2, NOW() - INTERVAL 2 HOUR),
('test_user_002', '{"type": "western", "latitude": 25.0420, "longitude": 121.5435, "radius": 1000}', 2, NOW() - INTERVAL 30 MINUTE),
('test_user_003', '{"type": "taiwanese", "latitude": 25.0257, "longitude": 121.5281, "radius": 3000}', 3, NOW() - INTERVAL 3 HOUR),
('test_user_004', '{"latitude": 25.0465, "longitude": 121.5156, "radius": 2500}', 8, NOW() - INTERVAL 45 MINUTE),
('test_user_005', '{"type": "vegetarian", "latitude": 25.0364, "longitude": 121.5687, "radius": 2000}', 2, NOW() - INTERVAL 1 DAY);

COMMIT;

-- 驗證資料插入
SELECT 'Restaurants' as table_name, COUNT(*) as count FROM restaurants
UNION ALL
SELECT 'User Preferences' as table_name, COUNT(*) as count FROM user_preferences  
UNION ALL
SELECT 'Search Logs' as table_name, COUNT(*) as count FROM search_logs;

-- 查看按類型分組的餐廳數量
SELECT type, COUNT(*) as restaurant_count 
FROM restaurants 
GROUP BY type 
ORDER BY restaurant_count DESC;