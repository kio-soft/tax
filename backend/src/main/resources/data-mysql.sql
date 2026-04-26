-- 默认管理员账号: admin / admin123
INSERT INTO sys_user (id, username, password, real_name, role, is_enabled)
VALUES (1, 'admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '系统管理员', 'ADMIN', TRUE)
ON DUPLICATE KEY UPDATE real_name = VALUES(real_name), is_enabled = VALUES(is_enabled);

-- 示例金融机构
INSERT INTO financial_institution (id, institution_name, institution_code, institution_type, contact_person, contact_phone, is_valid) VALUES
 (1, '中国工商银行', 'ICBC', '商业银行', '张三', '13800138001', TRUE),
 (2, '中国建设银行', 'CCB',  '商业银行', '李四', '13900139002', TRUE),
 (3, '中信证券',     'CITIC','证券公司', '钱七', '13500135005', TRUE)
ON DUPLICATE KEY UPDATE institution_name = VALUES(institution_name);

-- 示例个人税收居民
INSERT INTO individual_tax_resident
 (id, name, id_type, id_number, tax_resident_type, resident_countries, taxpayer_identification_number,
  current_address_country, current_address_province, current_address_city, declaration_date, is_valid)
VALUES
 (1, '张明',       '居民身份证', '110101199001011234', '中国税收居民', '中国', '110101199001011234', '中国', '北京市', '北京市', '2026-01-01', TRUE),
 (2, 'John Smith', '护照',       'E12345678',          '非居民',       '美国', '123-45-6789',         '美国', '纽约州', '纽约市', '2026-01-02', TRUE)
ON DUPLICATE KEY UPDATE name = VALUES(name);

-- 示例机构税收居民
INSERT INTO institution_tax_resident
 (id, institution_name, institution_type, registration_number, tax_resident_type, resident_countries,
  taxpayer_identification_number, institution_address_country, is_passive_nfe, declaration_date,
  authorizer_name, authorizer_position, is_valid)
VALUES
 (1, '北京科技有限公司', '有限责任公司', '91110101MA12345678', '中国税收居民', '中国', '91110101MA12345678', '中国', FALSE, '2026-01-01', '王经理',   '法定代表人', TRUE),
 (2, 'ABC Corporation',  '外国公司',     'US123456789',        '非居民',       '美国', 'US123456789',        '美国', TRUE,  '2026-01-02', 'John Doe', '授权代表',   TRUE)
ON DUPLICATE KEY UPDATE institution_name = VALUES(institution_name);
