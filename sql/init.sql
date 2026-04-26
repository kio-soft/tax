-- 非居民涉税报送系统 - 数据库初始化脚本
-- 数据库: MySQL 8.0+ / utf8mb4

-- 0. 系统用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50) NOT NULL,
  `password` VARCHAR(200) NOT NULL,
  `real_name` VARCHAR(100),
  `email` VARCHAR(100),
  `phone` VARCHAR(50),
  `role` VARCHAR(50) DEFAULT 'USER',
  `is_enabled` BOOLEAN DEFAULT TRUE,
  `last_login_at` TIMESTAMP NULL,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 1. 个人税收居民身份声明表
CREATE TABLE IF NOT EXISTS `individual_tax_resident` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `id_type` VARCHAR(50) NOT NULL,
  `id_number` VARCHAR(100) NOT NULL,
  `tax_resident_type` VARCHAR(50) NOT NULL,
  `resident_countries` VARCHAR(500),
  `taxpayer_identification_number` VARCHAR(100),
  `current_address_country` VARCHAR(100),
  `current_address_province` VARCHAR(100),
  `current_address_city` VARCHAR(100),
  `birth_place_country` VARCHAR(100),
  `birth_place_province` VARCHAR(100),
  `birth_place_city` VARCHAR(100),
  `declaration_date` DATE NOT NULL,
  `is_valid` BOOLEAN DEFAULT TRUE,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_name` (`name`),
  KEY `idx_id_number` (`id_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. 机构税收居民身份声明表
CREATE TABLE IF NOT EXISTS `institution_tax_resident` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `institution_name` VARCHAR(200) NOT NULL,
  `institution_type` VARCHAR(100) NOT NULL,
  `registration_number` VARCHAR(100) NOT NULL,
  `tax_resident_type` VARCHAR(50) NOT NULL,
  `resident_countries` VARCHAR(500),
  `taxpayer_identification_number` VARCHAR(100),
  `institution_address_country` VARCHAR(100),
  `institution_address_province` VARCHAR(100),
  `institution_address_city` VARCHAR(100),
  `is_passive_nfe` BOOLEAN DEFAULT FALSE,
  `declaration_date` DATE NOT NULL,
  `authorizer_name` VARCHAR(100) NOT NULL,
  `authorizer_position` VARCHAR(100) NOT NULL,
  `is_valid` BOOLEAN DEFAULT TRUE,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_institution_name` (`institution_name`),
  KEY `idx_registration_number` (`registration_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. 控制人税收居民身份声明表
CREATE TABLE IF NOT EXISTS `controller_tax_resident` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `institution_id` BIGINT,
  `name` VARCHAR(100) NOT NULL,
  `id_type` VARCHAR(50) NOT NULL,
  `id_number` VARCHAR(100) NOT NULL,
  `control_type` VARCHAR(100) NOT NULL,
  `control_percentage` DECIMAL(5,2),
  `tax_resident_type` VARCHAR(50) NOT NULL,
  `resident_countries` VARCHAR(500),
  `taxpayer_identification_number` VARCHAR(100),
  `current_address_country` VARCHAR(100),
  `current_address_province` VARCHAR(100),
  `current_address_city` VARCHAR(100),
  `birth_place_country` VARCHAR(100),
  `birth_place_province` VARCHAR(100),
  `birth_place_city` VARCHAR(100),
  `declaration_date` DATE NOT NULL,
  `is_valid` BOOLEAN DEFAULT TRUE,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_institution_id` (`institution_id`),
  CONSTRAINT `fk_controller_institution`
      FOREIGN KEY (`institution_id`)
      REFERENCES `institution_tax_resident` (`id`)
      ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. 金融机构表
CREATE TABLE IF NOT EXISTS `financial_institution` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `institution_name` VARCHAR(200) NOT NULL,
  `institution_code` VARCHAR(100) NOT NULL,
  `institution_type` VARCHAR(100) NOT NULL,
  `contact_person` VARCHAR(100),
  `contact_phone` VARCHAR(50),
  `is_valid` BOOLEAN DEFAULT TRUE,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_institution_code` (`institution_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. 金融账户表
CREATE TABLE IF NOT EXISTS `financial_account` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `account_number` VARCHAR(100) NOT NULL,
  `account_type` VARCHAR(100) NOT NULL,
  `financial_institution_id` BIGINT,
  `account_holder_type` VARCHAR(50) NOT NULL,
  `account_holder_id` BIGINT,
  `account_balance` DECIMAL(20,2) DEFAULT 0,
  `opening_date` DATE NOT NULL,
  `is_active` BOOLEAN DEFAULT TRUE,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_account_number` (`account_number`),
  KEY `idx_financial_institution_id` (`financial_institution_id`),
  CONSTRAINT `fk_account_institution`
      FOREIGN KEY (`financial_institution_id`)
      REFERENCES `financial_institution` (`id`)
      ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 默认管理员账号: admin / admin123
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `role`)
VALUES ('admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '系统管理员', 'ADMIN')
ON DUPLICATE KEY UPDATE `real_name` = VALUES(`real_name`);
