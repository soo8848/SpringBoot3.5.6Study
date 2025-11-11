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

        if (userRepository.existsByUsername(userVo.getUsername()) && userRepository.existsByEmail(userVo.getEmail())) {
            return false;
        }


        //UserRequest -> UserVO (비밀번호, Role)
        userVo.setPassword(bCryptPasswordEncoder.encode(userVo.getPassword()));
        userVo.setRole("ROLE_USER");
//        userVo.setRole("ROLE_ADMIN");
//        userVo.setRole("ROLE_MANAGER");
//        System.out.println(userVo);
        // 테이블에 등록 후에 true/false결정


        userRepository.save(User.builder()
                .username(userVo.getUsername())
                .password(userVo.getPassword())
                .email(userVo.getEmail())
                .role(userVo.getRole())
                .build());
        return true;
    }
}
