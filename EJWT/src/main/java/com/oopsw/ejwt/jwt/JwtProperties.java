package com.oopsw.ejwt.jwt;

public interface JwtProperties {
    String SECRET = "oopsw"; // 우리끼리만의 암호.
    int EXPIRATION_TIME = 1000 * 60 * 60; // 천분의 1초 == 30초
    String TOKEN_PREFIX = "Bearer "; // Bearer이랑 뒤에 공백한개 들어가는건 관례임. 시작 문자열 마지막 문자열을 넣기도 함.
    String HEADER_STRING = "Authorization"; // Authorization이라는 헤더 관례
}
