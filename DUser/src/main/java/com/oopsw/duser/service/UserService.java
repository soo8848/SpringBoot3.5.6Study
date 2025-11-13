package com.oopsw.duser.service;

import com.oopsw.duser.repository.User;
import com.oopsw.duser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final UserRepository userRepository;

    //회원가입 - email등등이 유일한 값인지 DB가 체크하지 않아서 서비스에서 체크해야 한다.
    public boolean join(UserVo userVo) {
        //입력받은 데이터 중복 여부 확인
        if (userRepository.findByUsername(userVo.getUsername()) != null) {
            return false;
        }


        //UserRequest -> UserVO (비밀번호, Role)
//        userVo.setPassword(bCryptPasswordEncoder.encode(userVo.getPassword()));
//        userVo.setRole("ROLE_USER");
//        userVo.setRole("ROLE_ADMIN");
//        userVo.setRole("ROLE_MANAGER");
//        System.out.println(userVo);
        // 테이블에 등록 후에 true/false결정


//        userRepository.save(User.builder()
//                .username(userVo.getUsername())
//                .password(userVo.getPassword())
//                .email(userVo.getEmail())
//                .role(userVo.getRole())
//                .build());
//        return true; // 어짜피 객체로 넘어가서 !=null인지 확인하니 코드가 짧아진다. <- 이게 가능한 이유는 밑에 있는 코드를 테스트해서임.
        return userRepository.save(
                User.builder()
                .username(userVo.getUsername())
                .email(userVo.getEmail())
                .password(bCryptPasswordEncoder.encode(userVo.getPassword()))
                .role("ROLE_ADMIN")
                .build()) != null; // JPA save는 실패할때가 없다.
    }
//    ㄴ 원래 서비스 단위 테스트도 해줘야됨 ㅇㅇ. 근데 귀찮으니 패스. 너네는 원래는 해야돼.
}
