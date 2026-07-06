-- ============================================
-- 校园失物招领系统 - 数据库建表脚本
-- Database: campus_lost_found
-- ============================================

CREATE DATABASE IF NOT EXISTS campus_lost_found
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE campus_lost_found;

-- 1. 用户表
CREATE TABLE user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  password VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
  real_name VARCHAR(50) COMMENT '真实姓名',
  phone VARCHAR(20) COMMENT '手机号',
  email VARCHAR(100) COMMENT '邮箱',
  avatar VARCHAR(255) COMMENT '头像URL',
  student_id VARCHAR(30) COMMENT '学号',
  status TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_username (username),
  INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 2. 物品分类表
CREATE TABLE item_category (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL COMMENT '分类名称',
  icon VARCHAR(100) COMMENT '分类图标',
  sort_order INT DEFAULT 0 COMMENT '排序序号',
  status TINYINT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='物品分类表';

-- 3. 失物表
CREATE TABLE lost_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL COMMENT '发布者ID',
  category_id INT NOT NULL COMMENT '分类ID',
  item_name VARCHAR(100) NOT NULL COMMENT '物品名称',
  description TEXT COMMENT '物品描述',
  lost_location VARCHAR(200) NOT NULL COMMENT '丢失地点',
  lost_date DATE NOT NULL COMMENT '丢失日期',
  contact_info VARCHAR(100) NOT NULL COMMENT '联系方式',
  status TINYINT DEFAULT 0 COMMENT '状态：0-待审核 1-已发布 2-已找到 3-审核不通过',
  audit_reason VARCHAR(255) COMMENT '审核不通过原因',
  auditor_id BIGINT COMMENT '审核人ID',
  audit_time DATETIME COMMENT '审核时间',
  view_count INT DEFAULT 0 COMMENT '浏览次数',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_user_id (user_id),
  INDEX idx_category_id (category_id),
  INDEX idx_status (status),
  INDEX idx_lost_date (lost_date),
  INDEX idx_item_name (item_name),
  CONSTRAINT fk_lost_user FOREIGN KEY (user_id) REFERENCES user(id),
  CONSTRAINT fk_lost_category FOREIGN KEY (category_id) REFERENCES item_category(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='失物表';

-- 4. 招领表
CREATE TABLE found_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL COMMENT '发布者ID',
  category_id INT NOT NULL COMMENT '分类ID',
  item_name VARCHAR(100) NOT NULL COMMENT '物品名称',
  description TEXT COMMENT '物品描述',
  found_location VARCHAR(200) NOT NULL COMMENT '捡到地点',
  found_date DATE NOT NULL COMMENT '捡到日期',
  contact_info VARCHAR(100) NOT NULL COMMENT '联系方式',
  status TINYINT DEFAULT 0 COMMENT '状态：0-待审核 1-已发布 2-已归还 3-审核不通过',
  audit_reason VARCHAR(255) COMMENT '审核不通过原因',
  auditor_id BIGINT COMMENT '审核人ID',
  audit_time DATETIME COMMENT '审核时间',
  view_count INT DEFAULT 0 COMMENT '浏览次数',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_user_id (user_id),
  INDEX idx_category_id (category_id),
  INDEX idx_status (status),
  INDEX idx_found_date (found_date),
  INDEX idx_item_name (item_name),
  CONSTRAINT fk_found_user FOREIGN KEY (user_id) REFERENCES user(id),
  CONSTRAINT fk_found_category FOREIGN KEY (category_id) REFERENCES item_category(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='招领表';

-- 5. 物品图片表
CREATE TABLE item_image (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  item_type TINYINT NOT NULL COMMENT '物品类型：1-失物 2-招领',
  item_id BIGINT NOT NULL COMMENT '物品ID',
  image_url VARCHAR(255) NOT NULL COMMENT '图片URL',
  sort_order INT DEFAULT 0 COMMENT '排序序号',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_item (item_type, item_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='物品图片表';

-- 6. 留言表
CREATE TABLE message (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  item_type TINYINT NOT NULL COMMENT '物品类型：1-失物 2-招领',
  item_id BIGINT NOT NULL COMMENT '物品ID',
  from_user_id BIGINT NOT NULL COMMENT '发送者ID',
  to_user_id BIGINT COMMENT '接收者ID',
  parent_id BIGINT COMMENT '父留言ID',
  content TEXT NOT NULL COMMENT '留言内容',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_item (item_type, item_id),
  INDEX idx_from_user (from_user_id),
  CONSTRAINT fk_msg_from_user FOREIGN KEY (from_user_id) REFERENCES user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='留言表';

-- 7. 匹配记录表
CREATE TABLE match_record (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  lost_item_id BIGINT NOT NULL COMMENT '失物ID',
  found_item_id BIGINT NOT NULL COMMENT '招领ID',
  match_score DECIMAL(5,2) NOT NULL COMMENT '匹配分数（0-100）',
  match_reason TEXT COMMENT '匹配原因',
  status TINYINT DEFAULT 0 COMMENT '状态：0-待确认 1-已确认 2-已排除',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_lost_item (lost_item_id),
  INDEX idx_found_item (found_item_id),
  CONSTRAINT fk_match_lost FOREIGN KEY (lost_item_id) REFERENCES lost_item(id),
  CONSTRAINT fk_match_found FOREIGN KEY (found_item_id) REFERENCES found_item(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='匹配记录表';

-- 8. 管理员表
CREATE TABLE admin (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE COMMENT '管理员用户名',
  password VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
  real_name VARCHAR(50) COMMENT '真实姓名',
  role TINYINT DEFAULT 1 COMMENT '角色：1-普通管理员 0-超级管理员',
  status TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
  last_login DATETIME COMMENT '最后登录时间',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员表';

-- 9. 审核日志表
CREATE TABLE audit_log (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  admin_id BIGINT NOT NULL COMMENT '操作管理员ID',
  item_type TINYINT NOT NULL COMMENT '物品类型：1-失物 2-招领',
  item_id BIGINT NOT NULL COMMENT '物品ID',
  action TINYINT NOT NULL COMMENT '操作：1-通过 2-拒绝',
  reason VARCHAR(255) COMMENT '操作原因',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  INDEX idx_admin (admin_id),
  INDEX idx_item (item_type, item_id),
  CONSTRAINT fk_audit_admin FOREIGN KEY (admin_id) REFERENCES admin(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='审核日志表';