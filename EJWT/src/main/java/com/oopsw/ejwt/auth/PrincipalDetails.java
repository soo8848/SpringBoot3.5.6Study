package com.oopsw.ejwt.auth;

import com.oopsw.ejwt.repository.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;

public class PrincipalDetails implements UserDetails {
    private User user;
    public PrincipalDetails(User user) {
        this.user = user;
    }
    public User getUser() {
        return user;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Collection<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
        //권환부여를 .add로 하는데
        authorities.add(new GrantedAuthority() { // 화살표 함수도 됨.
            @Override
            public String getAuthority() {
                return user.getRole(); // 이 부분을 유저에다가 맞춰줘야됨.
            }
        }); // 원래 인터페이스는 상속받아서 재정의해야됨.
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() { //이 메소드 자체는 내 마음대로 못바꾸지만 리턴을 user.getEmail(); 로 줘버리면 됨ㅇㅇ. 근데 일단 username으로 해놨으니 그거 리턴 *username으로 고정된게 아니란 것만 기억하기.
        return user.getUsername();
    }

}