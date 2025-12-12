package com.oopsw.ejwt.auth;

import com.oopsw.ejwt.jwt.JwtAuthenticationFilter;
import com.oopsw.ejwt.jwt.JwtBasicAuthenticationFilter;
import com.oopsw.ejwt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CorsFilter corsFilter;

    @Bean//자동일때와 다르게 수동으로 받아야되기 때문에 인자값을 받아야된다.
    public AuthenticationManager authenticationManager(AuthenticationConfiguration ac) throws Exception {
        return ac.getAuthenticationManager();
    }
    @Bean//위에서 올린애를 인자로 밀어넣어야된다. @레파지토리는 한번만 올라가면 되니 DI쓰기. <-- 이런건 회사가면 바뀔 수 있음.
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager am, UserRepository userRepository) throws Exception {
        http.csrf(csrf -> csrf.disable());
        //세션을 사용하지 않겠다. 라는 옵션이 필요함.
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // 로그인을할때 제이세션 pool이 만들어지는데 이걸 안쓰겠다. 라는 뜻 무상태를 쓰겠다.
        http.formLogin(form -> form.disable()); // 기존에 디폴트로 사용하는거 막기 1
        http.logout(logout -> logout.disable());  // 2
        http.httpBasic(httpBasic -> httpBasic.disable()); // 3
        //사용자가 직접 필터를 적용
        System.out.println("SecurityConfig");
        http.addFilter(corsFilter);
        http.addFilter(new JwtAuthenticationFilter(am)); // 1.2 JWT를 위한 수동을 위한 설정 // .addFilter하면 기존에 있던걸 내걸로 덮어씌우기하는 느낌.
        http.addFilter(new JwtBasicAuthenticationFilter(am, userRepository)); // 1.2 JWT를 위한 수동을 위한 설정 // .addFilter하면 기존에 있던걸 내걸로 덮어씌우기하는 느낌.


        http.authorizeHttpRequests(ar ->
                ar.requestMatchers("/api/jwt/user/**").authenticated()
                        .requestMatchers("/api/jwt/manager/**").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/api/jwt/admin/**").hasAnyRole("ADMIN")
                        .anyRequest().permitAll());
        return http.build();
    }
}
