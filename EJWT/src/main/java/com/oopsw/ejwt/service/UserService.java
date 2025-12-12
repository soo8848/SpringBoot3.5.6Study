package com.oopsw.ejwt.service;

import com.oopsw.ejwt.repository.User;
import com.oopsw.ejwt.repository.UserRepository;
import com.oopsw.ejwt.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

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
        return userRepository.save(
                User.builder()
                .username(userVo.getUsername())
                .email(userVo.getEmail())
                .password(bCryptPasswordEncoder.encode(userVo.getPassword()))
                .role("ROLE_ADMIN")
                .build()) != null;
    }

}
