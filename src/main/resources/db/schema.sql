-- 记账本数据库初始化脚本

CREATE DATABASE IF NOT EXISTS wx_accounting DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE wx_accounting;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id BIGINT PRIMARY KEY COMMENT '用户ID',
    open_id VARCHAR(64) NOT NULL COMMENT '微信OpenID',
    avatar_url VARCHAR(255) COMMENT '头像URL',
    nick_name VARCHAR(64) COMMENT '昵称',
    register_time DATETIME COMMENT '注册时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    UNIQUE KEY uk_open_id (open_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 记账记录表
CREATE TABLE IF NOT EXISTS record (
    id BIGINT PRIMARY KEY COMMENT '记录ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    amount DECIMAL(18, 2) NOT NULL COMMENT '金额',
    category_id VARCHAR(32) NOT NULL COMMENT '分类ID',
    category_name VARCHAR(32) COMMENT '分类名称',
    category_icon VARCHAR(16) COMMENT '分类图标',
    category_color VARCHAR(16) COMMENT '分类颜色',
    type VARCHAR(16) NOT NULL COMMENT '类型：expense-支出，income-收入',
    record_date DATE NOT NULL COMMENT '记录日期',
    remark VARCHAR(255) COMMENT '备注',
    images TEXT COMMENT '图片URL列表，JSON格式',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    INDEX idx_user_id (user_id),
    INDEX idx_record_date (record_date),
    INDEX idx_user_date (user_id, record_date),
    INDEX idx_type (type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='记账记录表';

-- 资金池表
CREATE TABLE IF NOT EXISTS fund_pool (
    id BIGINT PRIMARY KEY COMMENT '资金池ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    name VARCHAR(64) NOT NULL COMMENT '资金池名称',
    target_amount DECIMAL(18, 2) NOT NULL COMMENT '目标金额',
    current_amount DECIMAL(18, 2) DEFAULT 0 COMMENT '当前金额',
    deadline DATE COMMENT '截止日期',
    color VARCHAR(16) COMMENT '颜色',
    status VARCHAR(16) DEFAULT 'active' COMMENT '状态：active-进行中，completed-已完成',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    INDEX idx_user_id (user_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资金池表';

-- 资金池操作记录表
CREATE TABLE IF NOT EXISTS fund_operation (
    id BIGINT PRIMARY KEY COMMENT '操作记录ID',
    fund_id BIGINT NOT NULL COMMENT '资金池ID',
    type VARCHAR(16) NOT NULL COMMENT '操作类型：deposit-存入，withdraw-取出',
    amount DECIMAL(18, 2) NOT NULL COMMENT '金额',
    operation_date DATE NOT NULL COMMENT '操作日期',
    remark VARCHAR(255) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    INDEX idx_fund_id (fund_id),
    INDEX idx_operation_date (operation_date),
    INDEX idx_fund_date (fund_id, operation_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资金池操作记录表';

-- 预算表
CREATE TABLE IF NOT EXISTS budget (
    id BIGINT PRIMARY KEY COMMENT '预算ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    year INT NOT NULL COMMENT '年份',
    month INT NOT NULL COMMENT '月份',
    monthly_budget DECIMAL(18, 2) NOT NULL COMMENT '月预算金额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '是否删除：0-否，1-是',
    UNIQUE KEY uk_user_year_month (user_id, year, month),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预算表';
