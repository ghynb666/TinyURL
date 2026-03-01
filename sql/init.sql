CREATE DATABASE IF NOT EXISTS tinyurl DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE tinyurl;

CREATE TABLE IF NOT EXISTS url_mapping (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    original_url VARCHAR(2048) NOT NULL,
    short_code VARCHAR(10) NOT NULL UNIQUE,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expire_time DATETIME,
    visit_count INT DEFAULT 0,
    INDEX idx_short_code (short_code),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS access_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    short_code VARCHAR(10) NOT NULL,
    ip_address VARCHAR(50),
    user_agent VARCHAR(500),
    access_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_short_code (short_code),
    INDEX idx_access_time (access_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
