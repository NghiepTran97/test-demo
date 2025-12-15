-- Liquibase ChangeSet Header (Cần thiết nếu dùng .sql)
-- HACK: Để đơn giản hóa, ta giả định Liquibase sẽ chạy toàn bộ file SQL này.

-- -----------------------------------------------------------
-- 1. INSERT DỮ LIỆU MASTER (M_PREFECTURE VÀ M_REGION)
-- -----------------------------------------------------------
INSERT INTO M_PREFECTURE (prefecture_cd, prefecture_nm) VALUES
('13', 'Tokyo'),
('27', 'Osaka'),
('00', 'Others');

INSERT INTO M_REGION (region_cd, region_nm, use_type, delete_flg) VALUES
('KTO', 'Kanto', 'CORE', FALSE),
('KNS', 'Kansai', 'CORE', FALSE),
('OV', 'Overseas', 'AUX', FALSE);

-- -----------------------------------------------------------
-- 2. INSERT DỮ LIỆU CƠ BẢN (2 bản ghi mẫu)
-- -----------------------------------------------------------
INSERT INTO M_CONTACT (ref_cd, ref_nm, ref_kn, tel_no, prefecture_cd, region_cd, url_address) VALUES
('C001', 'Tokyo Event Hall', 'トウキョウイベントホール', '0312345678', '13', 'KTO', 'http://tokyo-event.com/1'),
('C002', 'Osaka Dome', 'オオサカドーム', '0698765432', '27', 'KNS', 'http://osaka-dome.com/2');


-- -----------------------------------------------------------
-- 3. INSERT 100 BẢN GHI LẶP (Dùng cho test Count > 80)
-- -----------------------------------------------------------
-- Sử dụng SQL thủ thuật để tạo 100 dòng, trong môi trường DEV/TEST

-- Tạo một chuỗi số từ 3 đến 102
WITH RECURSIVE NumberSeries AS (
    SELECT 3 AS i
    UNION ALL
    SELECT i + 1 FROM NumberSeries WHERE i < 102
)
INSERT INTO M_CONTACT (ref_cd, ref_nm, ref_kn, tel_no, prefecture_cd, region_cd, url_address)
SELECT
    CONCAT('C', LPAD(i, 4, '0')),
    CONCAT('Test Contact ', i),
    CONCAT('テストコンタクト', i),
    CONCAT('090', LPAD(i, 8, '0')),
    CASE WHEN i % 2 = 0 THEN '13' ELSE '27' END, -- Phân bổ 50/50 Tokyo/Osaka
    CASE WHEN i % 2 = 0 THEN 'KTO' ELSE 'KNS' END, -- Phân bổ 50/50 Kanto/Kansai
    CONCAT('http://testcontact-', i, '.com')
FROM NumberSeries;