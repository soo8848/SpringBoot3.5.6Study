package com.oopsw.duser.auth;

import com.oopsw.duser.repository.User;
import com.oopsw.duser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PrincipalDetailsService implements UserDetailsService { //6번

    private final UserRepository userRepository;


//  책 252p 와 비교  public UserDetails loadUserByUsername(String email) { return userRepository.findByemail(email).orElseThrow(() -> new IllegalArgumentException((email))); }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException { //loadUserByUsername콜백 메서드. Ioc랑은 다름. 애는 이미 떠잇다가 가로채는거고. 콜백 메서드는 이미 뒤에서 구현된 loadUserByUsername를 호출하는거라 콜백 패턴 이라는 말을 쓰는거임. IOC는백 그라운드에 한번만 올리는게 필요함. 왜? 공유해서 쓸려고.
        User user = userRepository.findByUsername(username); // 사용자 아아디로 사용자 정보를 찾는다. DB에서 찾는다.
        if (user != null) {
            return new PrincipalDetails(user); // 개발자가 결정. 왜 new야? 들어온 아이디에 따라서 다를 수 밖에 없으니까...
        }
        return null;
    }
}
