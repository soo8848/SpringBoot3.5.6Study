package com.oopsw.cjpa.service;

import com.oopsw.cjpa.repository.MemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class MemberServiceTest {

    @Autowired
    private MemberService memberService;

    @Autowired
    private MemberRepository memberRepository;

    @Test
    void addMember() {
        memberService.addMember("soo848",300);
    }

    @Test
    void updateMember() {
        memberService.updatePoint("soo848",300);
    }
}