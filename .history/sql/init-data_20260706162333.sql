-- ============================================
-- 校园失物招领系统 - 初始数据
-- ============================================

USE campus_lost_found;

-- 物品分类数据
INSERT INTO item_category (name, icon, sort_order) VALUES
('电子产品', 'bi-phone', 1),
('证件卡片', 'bi-credit-card', 2),
('书籍文具', 'bi-book', 3),
('衣物饰品', 'bi-handbag', 4),
('钥匙钱包', 'bi-wallet', 5),
('生活用品', 'bi-cup', 6),
('运动器材', 'bi-ball', 7),
('其他物品', 'bi-box', 8);

-- 默认管理员 (密码: admin123, BCrypt加密)
-- BCrypt hash for 'admin123'
INSERT INTO admin (username, password, real_name, role, status) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh', '系统管理员', 0, 1);