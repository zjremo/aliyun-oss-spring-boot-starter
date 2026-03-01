package com.aliyun.oss;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// 1. 将配置类注册为Bean
// 2. 将配置文件application.properties等中的值绑定到Java对象上面
@EnableConfigurationProperties(AliyunOSSProperties.class) // 自动将AliyunOSSProperties注册为Bean
public class AliyunOSSAutoConfiguration {

    @Bean
    public AliyunOSSOperator aliyunOSSOperator(AliyunOSSProperties aliyunOSSProperties){
        return new AliyunOSSOperator(aliyunOSSProperties);
    }
}
