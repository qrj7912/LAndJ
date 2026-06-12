package com.LAndJ.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * Mybatis配置文件
 * @author qrj
 * @version 1.0
 */
@Configuration
@MapperScan(basePackages = "com.LAndJ.dao")
public class MybatisConfig {

}