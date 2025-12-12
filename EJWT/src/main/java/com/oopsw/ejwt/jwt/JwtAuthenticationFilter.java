package com.oopsw.ejwt.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.oopsw.ejwt.auth.PrincipalDetails;
import com.oopsw.ejwt.vo.UserVo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Date;
import java.util.Map;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter { //상속 받은애라 IO익셉션을 마음대로 던질 수 없음.
    private final AuthenticationManager authenticationManager; //1.1 매니저는 이미 있는걸 전달받는 거다. 그래서 해줘야될 시큐리티 설정이있음


    @Override//내가 가로채서 처리할때. yes도 있고 no도 있는 상황
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        System.out.println("login 시도를 위한 필터");

        ObjectMapper mapper = new ObjectMapper();
        try {//1. 로그인할 준비
        UserVo inputData = mapper.readValue(request.getInputStream(), UserVo.class);
//            System.out.println("inputData:" +inputData);
            //로그인 시도 formLogin 못씀. 그러면? 1.2 계정 토큰으로 변경
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(inputData.getUsername(), inputData.getPassword());
            // 2. 실제 로그인
            Authentication auth = authenticationManager.authenticate(authRequest); //애가 연결해줌 --> 연결되면 principal객체가 자동으로 만들어짐. (오브젝트로 가져오니까 PD로 캐스팅)
            PrincipalDetails principalDetails =(PrincipalDetails) auth.getPrincipal();
            System.out.println(principalDetails.getUser());
            return auth;
        } catch (IOException e){
            e.printStackTrace();
        }
        return null;
//        return super.attemptAuthentication(request, response);
    }

    @Override//자동으로 yes만 넘겨주는 상황. 입력값은 원래 전달해주는건데 요청, 응답, 어쓰 결과 == 로그인결과 다 넘겨준다. 그래서 이 메소드만 통과하면 로그인이 성공했다. 라고 판단.
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
//        super.successfulAuthentication(request, response, chain, authResult);
        //3. 성공적으로 로그인한 상황 - JWT 생성
        System.out.println("success로그인 ok!!");
        PrincipalDetails resultDetails =(PrincipalDetails) authResult.getPrincipal();
        String jwtToken = JWT.create()//빌더 타입 - 토큰 형식 정하기 // .builder.builder 대신 .create().sign()
                .withSubject(resultDetails.getUsername())
                .withExpiresAt(new Date(System.currentTimeMillis()+JwtProperties.EXPIRATION_TIME))
                .withClaim("id",resultDetails.getUser().getId())
                .withClaim("username",resultDetails.getUser().getUsername())
//                .sign(Algorithm.HMAC256(JwtProperties.SECRET));
                 .sign(Algorithm.HMAC512(JwtProperties.SECRET.getBytes()));
        System.out.println(jwtToken);
        //4. 웹 브라우저에 JWT 전달
        // 브라우저로 내려주기
//        response.addHeader("Authorization", "Bearer " + jwtToken);
        response.addHeader(JwtProperties.HEADER_STRING, JwtProperties.TOKEN_PREFIX+jwtToken);
//        response.setContentType("application/json; charset=UTF-8");
        response.getWriter().println(Map.of("message","loginOK"));//이왕이면 json으로 로그인 성공했다는 메시지 띄우기.

        // 혹은 바디로 내려도 됨x
        // response.setContentType("application/json; charset=UTF-8");
        // response.getWriter().write("{\"token\": \"Bearer " + jwtToken + "\"}");
    }
}
