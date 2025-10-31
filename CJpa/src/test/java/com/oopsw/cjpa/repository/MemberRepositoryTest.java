package com.oopsw.cjpa.repository;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@Slf4j
@SpringBootTest
class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @BeforeEach
    void addMembers() {
        for (int i = 0; i <=10 ; i++) { //이렇게 i를 밖에서 빼서 DB에서 따로 관리하면 시퀀스랑 자동증가를 안쓰고도 중복하지 않는 PK 설정이 가능하다.
            memberRepository.save(Members.builder()
                    .memberId("m_" + i)
                    .point(i)
                    .build());
        }
    }

    @Test
    void findAll() {
        log.info("파인드올(): " + String.valueOf(memberRepository.findAll()));
    }


}