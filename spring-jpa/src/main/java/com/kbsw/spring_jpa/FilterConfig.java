package com.kbsw.spring_jpa;

import com.kbsw.spring_jpa.filter.AdminCheckFilter;
import com.kbsw.spring_jpa.filter.LoginCheckFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<LoginCheckFilter> loginCheckFilter(){
        FilterRegistrationBean<LoginCheckFilter> bean=new FilterRegistrationBean<>();
        bean.setFilter(new LoginCheckFilter());
        bean.addUrlPatterns("/auth/*","/admin/*","/user/*");
        bean.setOrder(1);//필터 실행 순서 1번
        return bean;
    }

    @Bean
    public FilterRegistrationBean<AdminCheckFilter> adminCheckFilter(){
        FilterRegistrationBean<AdminCheckFilter> bean=new FilterRegistrationBean<>();
        bean.setFilter(new AdminCheckFilter());
        bean.addUrlPatterns("/admin/*");
        bean.setOrder(2);//필터 실행 순서 2번
        return bean;
    }
}
