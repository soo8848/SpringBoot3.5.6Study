package com.oopsw.ejwt.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.oopsw.ejwt.auth.PrincipalDetails;
import com.oopsw.ejwt.repository.User;
import com.oopsw.ejwt.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import java.io.IOException;

@Slf4j
public class JwtBasicAuthenticationFilter extends BasicAuthenticationFilter {
    private UserRepository userRepository;
    public JwtBasicAuthenticationFilter(AuthenticationManager authenticationManager, UserRepository userRepository) {
        super(authenticationManager);
        this.userRepository = userRepository;
        log.info("인증 - 인가 사용자 정의 필터");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
//        super.doFilterInternal(request, response, chain); //super 안쓰고 입력값으로 filterchain 내가 원하는 시점에 불러오겠다 라는 의미. config에서 메소드로 불러오는 것도 가능한데 그것 보다 저렇게들 많이 씀.
        log.info("doFilterInternal" + request.getRequestURI()); // URL은 아이피 기준. URI는 도메인 기준 고유 구분자(아이덴티)
        //1. header에 원하는 토큰이 있는지 확인. 하게 유도.
        String jwtToken = request.getHeader(JwtProperties.HEADER_STRING);
        log.info("jwtToken: " + jwtToken);
        if(jwtToken == null || !jwtToken.trim().startsWith(JwtProperties.TOKEN_PREFIX)) {// .trim()으로 앞 뒤 공백 제거
            chain.doFilter(request, response);
            return;
        }
        jwtToken = jwtToken.replace(JwtProperties.TOKEN_PREFIX, ""); // 실제 토큰에는 Bearer이 없으므로 빈공간으로 바꾸기
        //2. JWT 토큰에서 내가 원하는 값 추출 책280p- username
        String username = JWT.require(Algorithm.HMAC512(JwtProperties.SECRET))
                .build().verify(jwtToken).getClaim("username").asString();
        log.info("username: " + username);

        //유효한 시간 여부 체크
        //3. 유효한 정보 인지 확인. -이때 인증, 인가 상태 체크 후 전달.
        if (username !=null){
            User user = userRepository.findByUsername(username);
            //인증은 되는데 인가 체크가 안될 수 있으니
            PrincipalDetails principalDetails = new PrincipalDetails(user);
            Authentication auth = new UsernamePasswordAuthenticationToken(principalDetails, null, principalDetails.getAuthorities());
            // 혹시라도 세션을 일부 메모리로 쓰는 경우를 위해 (서버 메로리를 상징적으로 Contexte라 하는데 거기에 내 auth 정보 주기)
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }

}