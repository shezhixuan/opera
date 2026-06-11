package com.opera;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 国韵戏曲宣传管理系统 - 主启动类
 * 
 * @author Opera Team
 * @version 1.0.0
 */
@SpringBootApplication
@MapperScan("com.opera.mapper")
public class OperaApplication {

    public static void main(String[] args) {
        SpringApplication.run(OperaApplication.class, args);
        System.out.println("\n==================================================");
        System.out.println("   国韵戏曲宣传管理系统启动成功!");
        System.out.println("   访问地址: http://localhost:8080");
        System.out.println("==================================================\n");
    }
}
