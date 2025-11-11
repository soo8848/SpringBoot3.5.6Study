package com.oopsw.cjpa.service;

import com.oopsw.cjpa.repository.MemberRepository;
import com.oopsw.cjpa.repository.Members;
import com.oopsw.cjpa.vo.MemberVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final  MemberRepository memberRepository;

    //회원등록
    public void addMember(String memberId, int point) {
        addMember1(new MemberVO(memberId, point));
    }

    public void addMember1(MemberVO vo) {
        Optional<Members> members = memberRepository.findById(vo.getMemberId());
        if(members.isPresent())
        {
            return;
        }
        memberRepository.save(Members.builder().
        memberId(vo.getMemberId()).point(vo.getPoint()).
                build());
    }

    //회원포인트 수정 - 주로 포인트가 발생 했을떄, 포인트를 차감했을때
    public void updatePoint(String memberId, int updatePoint) {
        Members m = memberRepository.findById(memberId).get();
        m.setPoint(m.getPoint() + updatePoint);
        memberRepository.save(m);
        // return true
    }

    //회원정보 삭제
    public Boolean deleteMember(MemberVO vo) {
        Optional<Members> members = memberRepository.findById(vo.getMemberId());
        if (members.isPresent()) {
            memberRepository.delete(members.get());
            return true;
        }
        return false;
    }

    //특정회원의 포인트 확인
    public Integer findMemberById(String memberId) {
        Optional<Members> members = memberRepository.findById(memberId);
        if (members.isPresent()) {
            return memberRepository.findById(memberId).get().getPoint();
        }

        return null;
    }

    //모든 회원 정보 확인
    public List<MemberVO> getMembers()
//    public List<Members> getMembers()
    {
//        return memberRepository.findAll(); // 상항에 따라 DB가 바꿀수도 있으니 두개가 묶여 있으면 안되니 요렇게 코딩하면 안된다.
        List<Members> members = memberRepository.findAll();
        List<MemberVO> resultMembers = new ArrayList<>(); // 자주 쓰는거라 Vo를 자동으로 파싱하는 애를 쓰기도 함.
        for(Members m : members) {
            resultMembers.add(new MemberVO(m.getMemberId(), m.getPoint()));
        }

        return resultMembers;
    }

}
