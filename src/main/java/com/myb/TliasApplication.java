package com.myb;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/*==========================================================================================================
This is a SpringBoot Program created by 柳贯一 on 2025-07
爱情不敌坚持泪、逆流河上万仙退
==========================================================================================================*/

/**
 * SpringBot项目启动文件
 * 项目中同时存在拦截器和过滤器时的拦截顺序：
 * 首先经过过滤器在再经过拦截器
 * */


@ServletComponentScan
@SpringBootApplication
public class TliasApplication {
    public static void main(String[] args) {
        SpringApplication.run(TliasApplication.class, args);
    }
}