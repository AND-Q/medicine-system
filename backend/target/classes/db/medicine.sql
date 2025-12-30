-- 创建数据库
CREATE DATABASE IF NOT EXISTS medicine_system DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_general_ci;

USE medicine_system;

-- 药品表
DROP TABLE IF EXISTS `medicine`;
CREATE TABLE `medicine` (
  `medicine_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '药品ID',
  `medicine_name` varchar(100) NOT NULL COMMENT '药品名称',
  `category` tinyint(1) NOT NULL COMMENT '药品分类（0-处方药，1-非处方药/OTC）',
  `specification` varchar(100) DEFAULT NULL COMMENT '药品规格',
  `manufacturer` varchar(100) DEFAULT NULL COMMENT '生产厂家',
  `approval_number` varchar(50) DEFAULT NULL COMMENT '批准文号',
  `ingredients` varchar(500) DEFAULT NULL COMMENT '药品成分',
  `indications` varchar(500) DEFAULT NULL COMMENT '适应症',
  `dosage` varchar(500) DEFAULT NULL COMMENT '用法用量',
  `adverse_reactions` varchar(500) DEFAULT NULL COMMENT '不良反应',
  `contraindications` varchar(500) DEFAULT NULL COMMENT '禁忌',
  `precautions` varchar(500) DEFAULT NULL COMMENT '注意事项',
  `price` decimal(10,2) DEFAULT NULL COMMENT '药品单价',
  `stock` int(11) DEFAULT '0' COMMENT '库存数量',
  `production_date` datetime DEFAULT NULL COMMENT '生产日期',
  `expiration_date` datetime DEFAULT NULL COMMENT '有效期至',
  `storage_conditions` varchar(100) DEFAULT NULL COMMENT '存储条件',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `del_flag` tinyint(1) DEFAULT '0' COMMENT '删除标志（0代表存在 1代表删除）',
  PRIMARY KEY (`medicine_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='药品信息表';

-- 插入示例数据
INSERT INTO `medicine` VALUES 
(1, '阿莫西林胶囊', 0, '0.25g*24粒', '哈药集团制药总厂', 'H10950001', '阿莫西林', '用于敏感菌所致的各种感染', '口服，一次1-2粒，一日3次', '偶见皮疹、瘙痒、荨麻疹、恶心、呕吐、腹泻等', '对青霉素类药物过敏者禁用', '过敏体质者慎用', 15.50, 100, '2023-01-01 00:00:00', '2025-01-01 00:00:00', '密封，阴凉干燥处保存', NULL, 'admin', '2023-04-01 10:00:00', '', NULL, 0),
(2, '布洛芬缓释胶囊', 1, '0.3g*10粒', '上海强生制药有限公司', 'H10950002', '布洛芬', '用于缓解轻至中度疼痛', '口服，一次1-2粒，一日2次', '可见胃部不适、恶心、呕吐', '对布洛芬过敏者禁用', '胃溃疡患者慎用', 25.80, 80, '2023-02-01 00:00:00', '2024-08-01 00:00:00', '密封，阴凉干燥处保存', NULL, 'admin', '2023-04-01 10:05:00', '', NULL, 0),
(3, '感冒灵颗粒', 1, '10g*10袋', '华润三九医药股份有限公司', 'H10950003', '对乙酰氨基酚、咖啡因、人工牛黄、马来酸氯苯那敏', '用于感冒引起的头痛、发热、鼻塞、流涕、咽痛等', '口服，一次1袋，一日3次', '偶见皮疹、瘙痒、恶心、呕吐等', '对本品过敏者禁用', '高血压、心脏病、糖尿病患者慎用', 18.50, 120, '2023-03-01 00:00:00', '2024-03-01 00:00:00', '密封，阴凉干燥处保存', NULL, 'admin', '2023-04-01 10:10:00', '', NULL, 0),
(4, '维生素C片', 1, '0.1g*100片', '华北制药股份有限公司', 'H10950004', '维生素C', '用于预防和治疗维生素C缺乏症', '口服，一次1-2片，一日3次', '偶见恶心、呕吐、腹泻等', '对本品过敏者禁用', '尿结石患者慎用', 12.00, 200, '2023-02-15 00:00:00', '2025-02-15 00:00:00', '密封，阴凉干燥处保存', NULL, 'admin', '2023-04-01 10:15:00', '', NULL, 0),
(5, '盐酸左氧氟沙星片', 0, '0.1g*10片', '齐鲁制药有限公司', 'H10950005', '盐酸左氧氟沙星', '用于敏感菌所致的各种感染', '口服，一次1-2片，一日2次', '偶见恶心、呕吐、腹泻、头晕等', '对本品过敏者禁用', '儿童、青少年、孕妇及哺乳期妇女禁用', 35.60, 50, '2023-01-20 00:00:00', '2024-07-20 00:00:00', '密封，阴凉干燥处保存', NULL, 'admin', '2023-04-01 10:20:00', '', NULL, 0); 