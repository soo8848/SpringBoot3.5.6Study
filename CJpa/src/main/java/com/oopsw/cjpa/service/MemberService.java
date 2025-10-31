package com.oopsw.cjpa.service;

import com.oopsw.cjpa.repository.MemberRepository;
import com.oopsw.cjpa.repository.Members;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final  MemberRepository memberRepository;

    //회원등록
    public void addMember(String memberId, int point) {
        addMember1(new MemberVO(memberId, point));
    }

    private void addMember1(MemberVO vo) {
        Optional<Members> members = memberRepository.findById(vo.getMemberId());
        if(members.isPresent())
        {
            return;
        }
        memberRepository.save(Members.builder().
        memberId(vo.getMemberId()).point(vo.getPoint()).
                build());
    }

    //회원포인트 수정

    //회원정보 삭제

    //특정회원의 포인트 확인

    //모든 회원 정보 확인


}
