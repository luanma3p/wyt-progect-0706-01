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
-- 如需重新生成hash，运行: mvn exec:java -Dexec.mainClass="com.campus.lostfound.util.PasswordUtil"
INSERT INTO admin (username, password, real_name, role, status) VALUES
('admin', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', '系统管理员', 0, 1);