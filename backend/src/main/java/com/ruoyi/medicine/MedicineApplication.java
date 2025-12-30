package com.ruoyi.medicine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

/**
 * 药品信息查询与管理系统启动类
 */
@SpringBootApplication
@MapperScan("com.ruoyi.medicine.mapper")
public class MedicineApplication {
    public static void main(String[] args) {
        SpringApplication.run(MedicineApplication.class, args);
    }
} 