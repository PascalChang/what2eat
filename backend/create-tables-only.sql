-- 只建立資料表的腳本（不包含範例資料）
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

COMMIT;