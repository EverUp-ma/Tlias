package com.myb.config;

import com.myb.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
  拦截器配置类
 */

@Configuration
public class WebConfig implements WebMvcConfigurer {

//    @Autowired
//    private TokenInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        // 拦截除了登录请求之外的所有请求
//        registry.addInterceptor(tokenInterceptor).addPathPatterns("/**").excludePathPatterns("/login");
//    }
}
