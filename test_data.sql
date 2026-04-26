-- 测试数据插入脚本

-- 1. 插入金融机构测试数据
INSERT INTO `financial_institution` (`institution_name`, `institution_code`, `institution_type`, `contact_person`, `contact_phone`) VALUES
('中国工商银行', 'ICBC', '商业银行', '张三', '13800138001'),
('中国建设银行', 'CCB', '商业银行', '李四', '13900139002'),
('中国农业银行', 'ABC', '商业银行', '王五', '13700137003'),
('中国银行', 'BOC', '商业银行', '赵六', '13600136004'),
('中信证券', 'CITIC', '证券公司', '钱七', '13500135005');

-- 2. 插入个人税收居民身份声明测试数据
INSERT INTO `individual_tax_resident` (`name`, `id_type`, `id_number`, `tax_resident_type`, `resident_countries`, `taxpayer_identification_number`, `current_address_country`, `current_address_province`, `current_address_city`, `birth_place_country`, `birth_place_province`, `birth_place_city`, `declaration_date`) VALUES
('张明', '居民身份证', '110101199001011234', '中国税收居民', '中国', '110101199001011234', '中国', '北京市', '北京市', '中国', '北京市', '北京市', '2026-01-01'),
('John Smith', '护照', 'E12345678', '非居民', '美国', '123-45-6789', '美国', '纽约州', '纽约市', '美国', '纽约州', '纽约市', '2026-01-02'),
('李华', '居民身份证', '310101199102022345', '中国税收居民', '中国', '310101199102022345', '中国', '上海市', '上海市', '中国', '上海市', '上海市', '2026-01-03'),
('Maria Garcia', '护照', 'ES12345678', '非居民', '西班牙', 'ES12345678Z', '西班牙', '马德里', '马德里', '西班牙', '马德里', '马德里', '2026-01-04');

-- 3. 插入机构税收居民身份声明测试数据
INSERT INTO `institution_tax_resident` (`institution_name`, `institution_type`, `registration_number`, `tax_resident_type`, `resident_countries`, `taxpayer_identification_number`, `institution_address_country`, `institution_address_province`, `institution_address_city`, `is_passive_nfe`, `declaration_date`, `authorizer_name`, `authorizer_position`) VALUES
('北京科技有限公司', '有限责任公司', '91110101MA12345678', '中国税收居民', '中国', '91110101MA12345678', '中国', '北京市', '北京市', FALSE, '2026-01-01', '王经理', '法定代表人'),
('ABC Corporation', '外国公司', 'US123456789', '非居民', '美国', 'US123456789', '美国', '加利福尼亚州', '洛杉矶', TRUE, '2026-01-02', 'John Doe', '授权代表'),
('上海贸易有限公司', '有限责任公司', '91310101MA87654321', '中国税收居民', '中国', '91310101MA87654321', '中国', '上海市', '上海市', FALSE, '2026-01-03', '李总', '总经理'),
('XYZ Limited', '外国公司', 'UK12345678', '非居民', '英国', 'UK12345678', '英国', '英格兰', '伦敦', TRUE, '2026-01-04', 'Jane Smith', '授权代表');

-- 4. 插入控制人税收居民身份声明测试数据
INSERT INTO `controller_tax_resident` (`institution_id`, `name`, `id_type`, `id_number`, `control_type`, `control_percentage`, `tax_resident_type`, `resident_countries`, `taxpayer_identification_number`, `current_address_country`, `current_address_province`, `current_address_city`, `birth_place_country`, `birth_place_province`, `birth_place_city`, `declaration_date`) VALUES
(1, '张明', '居民身份证', '110101199001011234', '股权控制', 60.00, '中国税收居民', '中国', '110101199001011234', '中国', '北京市', '北京市', '中国', '北京市', '北京市', '2026-01-01'),
(2, 'John Smith', '护照', 'E12345678', '股权控制', 75.00, '非居民', '美国', '123-45-6789', '美国', '纽约州', '纽约市', '美国', '纽约州', '纽约市', '2026-01-02'),
(3, '李华', '居民身份证', '310101199102022345', '股权控制', 55.00, '中国税收居民', '中国', '310101199102022345', '中国', '上海市', '上海市', '中国', '上海市', '上海市', '2026-01-03'),
(4, 'Maria Garcia', '护照', 'ES12345678', '股权控制', 80.00, '非居民', '西班牙', 'ES12345678Z', '西班牙', '马德里', '马德里', '西班牙', '马德里', '马德里', '2026-01-04');

-- 5. 插入金融账户测试数据
INSERT INTO `financial_account` (`account_number`, `account_type`, `financial_institution_id`, `account_holder_type`, `account_holder_id`, `account_balance`, `opening_date`) VALUES
('6222021234567890123', '活期存款', 1, '个人', 1, 10000.00, '2025-01-01'),
('6222021234567890124', '活期存款', 1, '个人', 2, 5000.00, '2025-01-02'),
('6222021234567890125', '定期存款', 2, '个人', 3, 50000.00, '2025-01-03'),
('6222021234567890126', '活期存款', 2, '个人', 4, 8000.00, '2025-01-04'),
('6222021234567890127', '对公账户', 3, '机构', 1, 1000000.00, '2025-01-05'),
('6222021234567890128', '对公账户', 3, '机构', 2, 500000.00, '2025-01-06'),
('6222021234567890129', '对公账户', 4, '机构', 3, 800000.00, '2025-01-07'),
('6222021234567890130', '对公账户', 4, '机构', 4, 1200000.00, '2025-01-08');
