package com.oopsw.duser.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //주로 처음에 또는 로딩할때 쓴다.
@EnableWebSecurity // filterChain에 등록해서 사용하겠다.
@RequiredArgsConstructor// SecurityFilterChain filterchain(HttpSecurity http) <- http 요청을 중간에 가로채서 내가 원하는 상태의 보안 설정을 하겠다. 왜해줘?-> 스프링 시큐리티가 디폴트가 login안하면 다 막고 login하면 다 풀어줘서 그렇다.
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests(ar ->
                ar.requestMatchers("/user/**").authenticated()
                        .anyRequest().permitAll());
        return http.build();
    }

}