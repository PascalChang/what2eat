-- 建立資料庫
CREATE DATABASE IF NOT EXISTS what2eat CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用資料庫
USE what2eat;

-- 餐廳表
CREATE TABLE IF NOT EXISTS restaurants (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(100) NOT NULL,
    address VARCHAR(500) NOT NULL,
    latitude DECIMAL(10, 8) NOT NULL,
    longitude DECIMAL(11, 8) NOT NULL,
    rating DECIMAL(3, 2),
    source VARCHAR(50) NOT NULL,
    external_id VARCHAR(255),
    phone VARCHAR(50),
    website VARCHAR(500),
    price_level INT,
    opening_hours TEXT,
    photo_urls TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_restaurant_type (type),
    INDEX idx_restaurant_location (latitude, longitude),
    INDEX idx_restaurant_rating (rating),
    UNIQUE KEY unique_external_source (external_id, source)
);

-- 使用者設定表
CREATE TABLE IF NOT EXISTS user_preferences (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id VARCHAR(100) NOT NULL,
    preferred_types TEXT,
    max_travel_time INT NOT NULL DEFAULT 30,
    transport_mode VARCHAR(20) NOT NULL DEFAULT 'driving',
    current_latitude DECIMAL(10, 8),
    current_longitude DECIMAL(11, 8),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY unique_user (user_id)
);

-- 餐廳搜尋記錄表
CREATE TABLE IF NOT EXISTS search_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id VARCHAR(100),
    search_params JSON,
    results_count INT,
    search_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_search_user (user_id),
    INDEX idx_search_time (search_time)
);

-- 插入範例餐廳資料
INSERT IGNORE INTO restaurants (name, type, address, latitude, longitude, rating, source, external_id, phone, price_level) VALUES
('鼎泰豐', 'chinese', '台北市大安區信義路二段194號', 25.0330, 121.5654, 4.5, 'manual', 'dtf-xinyi', '02-2321-8928', 3),
('春水堂', 'taiwanese', '台北市大安區復興南路一段107巷5弄18號', 25.0424, 121.5440, 4.2, 'manual', 'cwt-fuxing', '02-2778-3000', 2),
('欣葉日本料理', 'japanese', '台北市中山區南京東路二段206號', 25.0525, 121.5347, 4.3, 'manual', 'shinye-nanjing', '02-2567-4892', 4),
('添好運', 'chinese', '台北市信義區松壽路12號', 25.0356, 121.5645, 4.0, 'manual', 'thw-songshou', '02-8780-3663', 2),
('樂子餐廳', 'western', '台北市大安區復興南路一段107巷5弄15號', 25.0420, 121.5435, 4.4, 'manual', 'lz-fuxing', '02-2711-8915', 3),
('王品牛排', 'western', '台北市中山區南京東路三段219號', 25.0521, 121.5441, 4.1, 'manual', 'wp-nanjing', '02-2712-8901', 4),
('麥當勞', 'american', '台北市大安區忠孝東路四段181號', 25.0417, 121.5569, 3.8, 'manual', 'mcd-zhongxiao', '02-2776-5432', 1),
('海底撈', 'chinese', '台北市信義區松仁路28號', 25.0364, 121.5687, 4.6, 'manual', 'hdl-songren', '02-2723-4567', 3);

-- 插入範例使用者偏好
INSERT INTO user_preferences (user_id, preferred_types, max_travel_time, transport_mode, current_latitude, current_longitude) VALUES
('user001', 'chinese,japanese,korean', 20, 'driving', 25.0330, 121.5654),
('user002', 'western,italian,american', 30, 'walking', 25.0420, 121.5435);

COMMIT;