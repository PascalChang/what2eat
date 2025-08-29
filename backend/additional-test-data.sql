-- What2Eat 額外50筆測試資料
-- 以座標 (25.0330, 121.5654) 為中心，範圍40KM

USE what2eat;

INSERT INTO restaurants (name, type, address, latitude, longitude, rating, source, external_id, phone, website, price_level, opening_hours, photo_urls, created_at, updated_at) VALUES

-- 台北市中心區域 (距離中心 0-5KM)
('老四川巴蜀麻辣燙', 'chinese', '台北市大安區敦化南路一段187巷42號', 25.0356, 121.5489, 4.3, 'manual', 'sichuanla-001', '02-2776-8899', '', 2, '11:00-22:00', 'https://example.com/photos/sichuan1.jpg', NOW(), NOW()),
('金峰魯肉飯', 'taiwanese', '台北市中正區羅斯福路一段10號', 25.0425, 121.5181, 4.4, 'manual', 'jinfen-001', '02-2396-0808', '', 1, '08:00-20:00', '', NOW(), NOW()),
('三商巧福忠孝店', 'taiwanese', '台北市大安區忠孝東路四段223號B1', 25.0415, 121.5598, 3.6, 'manual', 'sanshang-001', '02-2778-9988', '', 1, '10:00-22:00', '', NOW(), NOW()),
('Mo-Mo-Paradise', 'japanese', '台北市信義區松仁路28號B2', 25.0364, 121.5687, 4.2, 'manual', 'momo-001', '02-8101-8888', 'https://www.momo-paradise.com.tw', 3, '11:30-22:00', 'https://example.com/photos/momo1.jpg', NOW(), NOW()),
('N.Y. Bagels Cafe', 'american', '台北市大安區忠孝東路四段181巷40弄20號', 25.0419, 121.5575, 4.0, 'manual', 'nybagels-001', '02-2731-6261', '', 2, '07:00-21:00', 'https://example.com/photos/bagel1.jpg', NOW(), NOW()),

-- 信義區、松山區 (距離中心 2-8KM)
('瓦城泰統', 'thai', '台北市信義區松壽路11號6F', 25.0358, 121.5647, 4.3, 'manual', 'wacheng-001', '02-8780-5500', 'https://www.wowprime.com', 3, '11:30-22:00', 'https://example.com/photos/thai1.jpg', NOW(), NOW()),
('麻辣鍋物語', 'chinese', '台北市松山區南京東路五段123號', 25.0515, 121.5789, 4.1, 'manual', 'malago-001', '02-2760-1234', '', 3, '17:00-02:00', 'https://example.com/photos/hotpot1.jpg', NOW(), NOW()),
('85度C松山店', 'taiwanese', '台北市松山區八德路四段138號', 25.0489, 121.5756, 3.8, 'manual', '85c-001', '02-2577-8585', 'https://www.85cafe.com', 1, '06:30-23:30', '', NOW(), NOW()),
('義大利屋', 'western', '台北市信義區基隆路一段178號', 25.0298, 121.5634, 4.0, 'manual', 'italian-001', '02-2757-9999', '', 3, '11:30-21:30', 'https://example.com/photos/italian1.jpg', NOW(), NOW()),
('老爺酒店中山日本料理', 'japanese', '台北市中山區中山北路二段37-1號12F', 25.0589, 121.5234, 4.5, 'manual', 'royal-jp-001', '02-2542-3266', 'https://www.hotelroyal.com.tw', 5, '11:30-14:00,18:00-21:30', 'https://example.com/photos/royal1.jpg', NOW(), NOW()),

-- 大安區、中正區擴展 (距離中心 3-10KM)
('胡同燒肉', 'japanese', '台北市大安區敦化南路二段81巷7號', 25.0267, 121.5489, 4.4, 'manual', 'hutong-001', '02-2325-5050', 'https://www.hutong.com.tw', 4, '17:30-01:00', 'https://example.com/photos/yakiniku1.jpg', NOW(), NOW()),
('金色三麥信義店', 'western', '台北市信義區松仁路90號2F', 25.0378, 121.5712, 4.1, 'manual', 'sunmai-001', '02-8789-3456', 'https://www.sunmai.com.tw', 3, '11:30-01:00', 'https://example.com/photos/beer1.jpg', NOW(), NOW()),
('小籠包之家', 'chinese', '台北市中正區金山南路一段121巷4號', 25.0298, 121.5267, 4.2, 'manual', 'xiaolongbao-001', '02-2395-1818', '', 2, '11:00-21:00', 'https://example.com/photos/xlb1.jpg', NOW(), NOW()),
('星巴克重慶店', 'american', '台北市中正區重慶南路一段57號', 25.0445, 121.5089, 3.9, 'manual', 'starbucks-001', '02-2331-0080', 'https://www.starbucks.com.tw', 2, '06:30-22:30', '', NOW(), NOW()),
('阿二麻辣食堂', 'chinese', '台北市大安區復興南路一段135巷18號', 25.0398, 121.5445, 4.0, 'manual', 'aer-mala-001', '02-2771-8899', '', 3, '11:30-14:30,17:30-22:00', 'https://example.com/photos/mala1.jpg', NOW(), NOW()),

-- 士林區、北投區 (距離中心 10-20KM)
('士林夜市大餅包小餅', 'taiwanese', '台北市士林區大東路14號', 25.0878, 121.5245, 4.1, 'manual', 'shilin-cake-001', '02-2881-5151', '', 1, '16:00-01:00', 'https://example.com/photos/shilin1.jpg', NOW(), NOW()),
('北投溫泉會館餐廳', 'taiwanese', '台北市北投區光明路258號', 25.1378, 121.5089, 4.2, 'manual', 'beitou-spa-001', '02-2891-2323', 'https://www.beitou-spa.com.tw', 4, '11:30-21:00', 'https://example.com/photos/beitou1.jpg', NOW(), NOW()),
('天母洋蔥', 'western', '台北市士林區天母東路50巷18號', 25.1189, 121.5278, 4.3, 'manual', 'tianmu-onion-001', '02-2876-8866', '', 3, '11:30-22:00', 'https://example.com/photos/onion1.jpg', NOW(), NOW()),
('陽明山美軍俱樂部', 'american', '台北市士林區凱旋路61號', 25.1456, 121.5234, 4.4, 'manual', 'yangming-001', '02-2861-6022', 'https://www.usc.com.tw', 4, '11:00-21:00', 'https://example.com/photos/usc1.jpg', NOW(), NOW()),
('淡水老街阿給', 'taiwanese', '台北市北投區中央北路一段62號', 25.1789, 121.5012, 3.9, 'manual', 'danshui-agei-001', '02-2621-3456', '', 1, '09:00-19:00', 'https://example.com/photos/agei1.jpg', NOW(), NOW()),

-- 內湖區、南港區 (距離中心 8-15KM)
('內湖737巷夜市', 'taiwanese', '台北市內湖區成功路四段737巷', 25.0789, 121.5678, 3.8, 'manual', 'neihu-night-001', '', '', 1, '17:00-24:00', '', NOW(), NOW()),
('南港CityLink美食街', 'mixed', '台北市南港區忠孝東路七段369號4F', 25.0512, 121.6089, 3.7, 'manual', 'nangang-food-001', '', '', 2, '11:00-22:00', '', NOW(), NOW()),
('涓豆腐內湖店', 'korean', '台北市內湖區文德路208號', 25.0845, 121.5756, 4.0, 'manual', 'tofu-neihu-001', '02-2627-5678', 'https://www.tofu.com.tw', 2, '11:30-22:00', 'https://example.com/photos/tofu1.jpg', NOW(), NOW()),
('漢來海港餐廳南港店', 'chinese', '台北市南港區經貿二路188號8F', 25.0634, 121.6123, 4.3, 'manual', 'hanlai-001', '02-2787-8899', 'https://www.hanlai.com.tw', 4, '11:30-14:30,17:30-21:30', 'https://example.com/photos/hanlai1.jpg', NOW(), NOW()),
('內湖科學園區便當街', 'mixed', '台北市內湖區瑞光路478巷', 25.0712, 121.5789, 3.5, 'manual', 'neihu-bento-001', '', '', 1, '11:00-14:00', '', NOW(), NOW()),

-- 文山區、木柵 (距離中心 8-18KM)
('政大後門夜市', 'taiwanese', '台北市文山區指南路二段', 24.9889, 121.5756, 3.9, 'manual', 'zhengda-001', '', '', 1, '17:00-01:00', '', NOW(), NOW()),
('木柵動物園餐廳', 'taiwanese', '台北市文山區新光路二段30號', 24.9967, 121.5812, 3.6, 'manual', 'zoo-rest-001', '02-2939-9611', '', 2, '09:00-17:00', '', NOW(), NOW()),
('景美夜市臭豆腐', 'taiwanese', '台北市文山區景中街', 24.9934, 121.5423, 4.0, 'manual', 'jingmei-tofu-001', '', '', 1, '16:00-24:00', 'https://example.com/photos/stinky1.jpg', NOW(), NOW()),
('貓空茶餐廳', 'taiwanese', '台北市文山區指南路三段40號', 24.9656, 121.5889, 4.2, 'manual', 'maokong-001', '02-2939-5025', 'https://www.maokong.com.tw', 3, '10:00-22:00', 'https://example.com/photos/maokong1.jpg', NOW(), NOW()),
('深坑老街豆腐', 'taiwanese', '新北市深坑區深坑街58號', 24.9945, 121.6156, 4.4, 'manual', 'shenkeng-001', '02-2662-3456', '', 2, '09:00-21:00', 'https://example.com/photos/shenkeng1.jpg', NOW(), NOW()),

-- 板橋、中和、永和 (距離中心 15-25KM)
('板橋大遠百美食街', 'mixed', '新北市板橋區中山路一段152號12F', 25.0134, 121.4634, 3.8, 'manual', 'banqiao-mega-001', '', '', 2, '11:00-22:00', '', NOW(), NOW()),
('府中15動畫故事館餐廳', 'taiwanese', '新北市板橋區府中路15號', 25.0089, 121.4678, 3.7, 'manual', 'fuzhong-001', '02-2968-3600', '', 2, '09:00-18:00', '', NOW(), NOW()),
('中和環球購物中心', 'mixed', '新北市中和區中山路三段122號', 25.0045, 121.4889, 3.9, 'manual', 'zhonghe-global-001', '', '', 2, '11:00-22:00', '', NOW(), NOW()),
('永和豆漿大王', 'taiwanese', '新北市永和區中正路284號', 25.0178, 121.5123, 4.1, 'manual', 'yonghe-001', '02-2943-7788', '', 1, '05:00-13:00', 'https://example.com/photos/soy1.jpg', NOW(), NOW()),
('樂華夜市胡椒餅', 'taiwanese', '新北市中和區永平路', 25.0023, 121.4945, 4.2, 'manual', 'lehua-001', '', '', 1, '17:00-01:00', 'https://example.com/photos/pepper1.jpg', NOW(), NOW()),

-- 新店、三重、蘆洲 (距離中心 15-30KM)
('新店碧潭餐廳', 'taiwanese', '新北市新店區新店路207號', 24.9567, 121.5334, 4.0, 'manual', 'xindian-001', '02-2911-5566', '', 3, '11:00-21:00', 'https://example.com/photos/bitan1.jpg', NOW(), NOW()),
('三重夜市', 'taiwanese', '新北市三重區文化北路', 25.0689, 121.4845, 3.8, 'manual', 'sanchong-001', '', '', 1, '17:00-24:00', '', NOW(), NOW()),
('蘆洲湧蓮寺小吃', 'taiwanese', '新北市蘆洲區得勝街96號', 25.0845, 121.4734, 3.9, 'manual', 'luzhou-001', '', '', 1, '10:00-20:00', '', NOW(), NOW()),
('安坑輕軌站餐廳', 'mixed', '新北市新店區安興路', 24.9234, 121.5089, 3.6, 'manual', 'ankeng-001', '', '', 2, '11:00-21:00', '', NOW(), NOW()),
('三重菜寮重陽橋小吃', 'taiwanese', '新北市三重區重陽路一段', 25.0756, 121.4923, 3.7, 'manual', 'cailiao-001', '', '', 1, '16:00-23:00', '', NOW(), NOW()),

-- 基隆、汐止 (距離中心 20-35KM)
('基隆廟口夜市', 'taiwanese', '基隆市仁愛區愛四路', 25.1289, 121.7389, 4.3, 'manual', 'keelung-001', '', '', 1, '15:00-24:00', 'https://example.com/photos/keelung1.jpg', NOW(), NOW()),
('汐止星座花園餐廳', 'western', '新北市汐止區大同路一段369號', 25.0634, 121.6434, 4.1, 'manual', 'xizhi-001', '02-2641-8899', '', 3, '11:30-21:30', 'https://example.com/photos/xizhi1.jpg', NOW(), NOW()),
('基隆海科館餐廳', 'taiwanese', '基隆市中正區北寧路367號', 25.1356, 121.7456, 3.8, 'manual', 'nmmst-001', '02-2469-6000', '', 2, '09:00-17:00', '', NOW(), NOW()),
('汐止老街小吃', 'taiwanese', '新北市汐止區中正路', 25.0567, 121.6378, 3.9, 'manual', 'xizhi-old-001', '', '', 1, '10:00-20:00', '', NOW(), NOW()),
('基隆正濱漁港餐廳', 'taiwanese', '基隆市中正區正濱路', 25.1445, 121.7434, 4.2, 'manual', 'zhengbin-001', '02-2463-5678', 'https://www.zhengbin.com.tw', 3, '11:00-20:00', 'https://example.com/photos/fishing1.jpg', NOW(), NOW()),

-- 桃園機場、林口 (距離中心 25-40KM)
('桃園機場第一航廈美食街', 'mixed', '桃園市大園區航站南路9號', 25.0789, 121.2334, 3.5, 'manual', 'airport-t1-001', '', '', 2, '05:00-23:00', '', NOW(), NOW()),
('桃園機場第二航廈', 'mixed', '桃園市大園區航站南路9號', 25.0723, 121.2289, 3.6, 'manual', 'airport-t2-001', '', '', 2, '05:00-23:00', '', NOW(), NOW()),
('林口三井Outlet美食街', 'mixed', '新北市林口區文化三路一段356號', 25.0845, 121.3456, 4.0, 'manual', 'linkou-mitsui-001', '', '', 2, '11:00-22:00', 'https://example.com/photos/outlet1.jpg', NOW(), NOW()),
('林口長庚醫院美食街', 'mixed', '桃園市龜山區復興街5號', 25.0567, 121.3789, 3.7, 'manual', 'cgmh-001', '', '', 2, '07:00-21:00', '', NOW(), NOW()),
('華泰名品城', 'mixed', '桃園市中壢區春德路189號', 24.9945, 121.2156, 3.9, 'manual', 'gloria-001', '', '', 3, '10:00-22:00', 'https://example.com/photos/gloria1.jpg', NOW(), NOW()),

-- 淡水、八里 (距離中心 25-35KM)  
('淡水老街阿婆鐵蛋', 'taiwanese', '新北市淡水區中正路135號', 25.1689, 121.4389, 4.0, 'manual', 'danshui-egg-001', '', '', 1, '09:00-21:00', 'https://example.com/photos/iron-egg1.jpg', NOW(), NOW()),
('八里左岸餐廳', 'western', '新北市八里區觀海大道36號', 25.1534, 121.4012, 4.2, 'manual', 'bali-001', '02-2610-3456', 'https://www.bali-left.com.tw', 3, '11:00-21:00', 'https://example.com/photos/bali1.jpg', NOW(), NOW()),
('淡水漁人碼頭餐廳', 'taiwanese', '新北市淡水區觀海路91號', 25.1789, 121.4234, 4.1, 'manual', 'fisherman-001', '02-2805-8899', '', 3, '11:00-22:00', 'https://example.com/photos/fisherman1.jpg', NOW(), NOW()),
('淡江大學城小吃', 'taiwanese', '新北市淡水區英專路151號', 25.1745, 121.4456, 3.8, 'manual', 'tamkang-001', '', '', 1, '11:00-21:00', '', NOW(), NOW()),
('八里十三行博物館餐廳', 'taiwanese', '新北市八里區博物館路200號', 25.1456, 121.3989, 3.9, 'manual', 'museum-001', '02-2619-1313', '', 2, '09:30-17:00', '', NOW(), NOW());

COMMIT;

-- 驗證新增資料
SELECT COUNT(*) as total_restaurants FROM restaurants;
SELECT type, COUNT(*) as count FROM restaurants GROUP BY type ORDER BY count DESC;
SELECT 
    ROUND(
        (6371 * acos(
            cos(radians(25.0330)) * 
            cos(radians(latitude)) * 
            cos(radians(longitude) - radians(121.5654)) + 
            sin(radians(25.0330)) * 
            sin(radians(latitude))
        )), 2
    ) AS distance_km,
    name,
    address
FROM restaurants 
ORDER BY distance_km 
LIMIT 10;