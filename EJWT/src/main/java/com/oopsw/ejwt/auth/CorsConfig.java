package com.oopsw.ejwt.auth;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter() {
        System.out.println("필터는 스프링시큐리티랑다르게 기본문법 --> 전체 환경설정이라 corsFilter서버띄울때메모리에미리올라감.");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true); // 1 json 데이터를 자바스크립트처리
        config.addAllowedOriginPattern("*"); // 2
        config.addAllowedHeader("*"); // 3
        config.addAllowedMethod("*"); // 4
        config.setExposedHeaders(Arrays.asList("Access-Control-Allow-Headers", "Authorization"));
        source.registerCorsConfiguration("/**", config); // 5
        return new CorsFilter(source);
    }
}
