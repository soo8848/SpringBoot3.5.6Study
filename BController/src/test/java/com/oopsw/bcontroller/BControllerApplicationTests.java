package com.oopsw.bcontroller;

import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest// <- 애가 서버에 있는 모든 파일을 읽어옴. 서버 없이도 기초코드 테스트 가능하다는게 가장 큰 장점.
class BControllerApplicationTests {

    @Test
    void 유니티_테스트_시작() {
        assertTrue(true);
    }

    @DisplayName("이해당사자에게 전달하는 메시지")
    @Test
    void unitTestStart() {
        assertTrue(1==1);
    }

    @DisplayName("aseertJ연습")
    @Test
    void unitTestEnd() {
        assertThat(1==1).isTrue();
    }

}
