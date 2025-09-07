package com.itheima.config;//package com.itheima.config;
//
//import com.itheima.interceptor.TokenInterceptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
///**
// * 配置类，用于配置SpringMVC，注册拦截器。。。
// */
//@Configuration
//public class WebConfig implements WebMvcConfigurer {
//
//    //注入
//    @Autowired
//    private TokenInterceptor tokenInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry){
//        registry.addInterceptor(tokenInterceptor)
//                .addPathPatterns("/**")
//                .excludePathPatterns("/login"); //  添加拦截器，拦截所有请求,除了登录请求
//    }
//}
