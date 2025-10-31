package com.oopsw.cjpa.controller;

import com.oopsw.cjpa.domain.MemberRequest;
import com.oopsw.cjpa.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class MemberRestController {

    private final MemberService memberService;

    //회원 등록
    @PostMapping
    public ResponseEntity<Map<String,String>> createMember(@RequestBody MemberRequest request) {
        try {
            // 서비스에서 insert 시도 (void 메서드)
            memberService.addMember(request.getMemberId(), request.getPoint());

            // 예외가 발생하지 않았다면 성공 → 201
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "회원 생성 성공"));
        } catch (DataIntegrityViolationException e) {
            // 예: PK 중복 등 DB 제약조건 위반
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "회원 생성 실패: 이미 존재"));
        } catch (Exception e) {
            // 기타 서버 오류
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "회원 생성 중 오류 발생"));
        }
//        memberService.addMember(request.getMemberId(), request.getPoint());
//        return ResponseEntity.status(HttpStatus.CREATED).build();
//        return ResponseEntity.ok().body(Map.of("message", "add member success"));
    }

}
