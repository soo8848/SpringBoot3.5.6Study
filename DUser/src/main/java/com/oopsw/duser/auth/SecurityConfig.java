package com.oopsw.duser.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //주로 처음에 또는 로딩할때 쓴다.
@EnableWebSecurity // filterChain에 등록해서 사용하겠다.
@RequiredArgsConstructor// SecurityFilterChain filterchain(HttpSecurity http) <- http 요청을 중간에 가로채서 내가 원하는 상태의 보안 설정을 하겠다. 왜해줘?-> 스프링 시큐리티가 디폴트가 login안하면 다 막고 login하면 다 풀어줘서 그렇다.
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

     //    “설정서(HttpSecurity)”를 만들고 → “실제 필터 체인(SecurityFilterChain)”을 생성하는 과정.

    //    SecurityConfig는 “스프링 시큐리티의 기본 보안 정책”을 커스터마이징하는 설정 클래스고,
    //    HttpSecurity로 보안 규칙을 정의한 뒤, SecurityFilterChain으로 실제 필터 체인을 만들어 Bean으로 등록하는 구조다.

     //상위: HttpSecurity 보안 설정을 “빌더 스타일”로 구성하는 객체
    //하위 : SecurityFilterChain 최종적으로 만들어진 보안 필터들의 묶음(FilterChain)
    @Bean // 애매한 빌드 패턴(?) 이름이 다른데 리턴이 가능한가요? ex) 이미 모든 객체는 Object를 상속받고 있는 것처럼. 애도 상위에서 상속받는 무언가가 있구나를 알아야됨. 마우스 클릭하면 보임. 상속 구조를 알아야됨. -> 이런거. 일을 하는 방법론을 배워라.
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { //HttpSecurity http
        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests(ar ->
                ar.requestMatchers("/user/**").authenticated() // /user로 가면 에러페이지로 뜬다. -> 이것도 일종의 리다이렉트
                .requestMatchers("/manager/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().permitAll());

        //사용자 정의 UI 연동
        http.formLogin(form ->
                form.loginPage("/loginView")
                        .loginProcessingUrl("/login") // 시스템이 만든 로그인 추가 -> 근데 꼭 찝어서 매핑하고 싶은건 어떻게 해? MemberId pw이런식으로 넣어놓은건?
//                        .usernameParameter("email")   // ㄴ 그건 로그인을 username이 아니라 이메일로 하고 싶으면~ 이렇게~ 다만, 이건 로그인 페이지 html의 "id=username"을 변경해줘서 맞춰야됨.
//                        .passwordParameter("password")
                        .defaultSuccessUrl("/user")
                        .failureUrl("/joinView") /// ?error=true 생략
//                       ㄴ 내부적 으로 동일한 의미. failureHandler(new SimpleUrlAuthenticationFailureHandler("/joinView"))
        );
        return http.build(); //SecurityFilterChain가 HttpSecurity를 상속받고 있을 것이다. 가 추론이됨.
    }
}

//작동 흐름 요약
//서버 시작 시 → @EnableWebSecurity 로 시큐리티 모듈 활성화됨.
//스프링이 SecurityConfig 를 스캔해서 @Bean 등록.
//securityFilterChain() 실행 → 필터 체인 생성.
//HttpSecurity 설정 내용(csrf, authorizeHttpRequests 등)이
//내부 필터에 주입됨.
//웹 요청 들어올 때마다 이 필터 체인이 모든 요청을 가로채서 인증/인가 로직 수행.