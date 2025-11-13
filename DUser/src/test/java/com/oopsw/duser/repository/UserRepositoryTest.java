package com.oopsw.duser.repository;

import org.hibernate.annotations.CreationTimestamp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserRepositoryTest {

//    private Long id; //ERD의 핵심은 엔티티가 관계를 맺어서 설계를 그리는 것이였다. 이름 앞에다가. 누구의 아이디인지를 명시. 마이크로소프트 단위로 돌아가는걸 테이블이 하나라면 엔티티도 하나로 돌아가게된다. 독립적으로 이루어지면 그 안에 관계가 의미가 없어지니 나만 알면되는거지 다른 사람한테 폴인 키로 넘어갈 필요가없다. 나중에 연결고리로 사용할때 중요한의미를 담고 있는거지. 지금은 큰 의미가 없다.
//    //제약조건. 의미를 다 부여
//    private String username;
//    private String password;
//    private String email; // 유니크로 해논게 아니라서 오류가 절대 안난다. 유일한 값일거 같지만 현실적으로 유일하다는건 없는 경우가 많다.
//    private String role; //ROLE_USER, ROLE_ADMIN ... 요런 애들이 들어가지는 것이다.
//    @CreationTimestamp
//    private Timestamp createdAt;

    @Autowired
    UserRepository userRepository;

    //    T와 S extends T 의 차이는 **“포괄적인 타입” vs “하위 타입까지 허용하는 구체적 타입”**이에요.
    //    T를 상속(또는 구현)한 하위 타입도 저장 가능하게 하겠다
    @Test
    public void addUserTest() { //JPA의 .save에 출력 입력이 제네릭 타입 S로 되어 있는데 이게 뭐냐? <S extends T>	S는 T(엔티티 타입)의 하위 타입이라는 뜻 S save(S entity)	S 타입의 객체를 받아서, 같은 타입의 객체를 반환
        if(userRepository.findByUsername("u") != null)
            throw new RuntimeException("이름은 중복 될 수 없습니다.");

        User u1 = userRepository.save(User.builder()
                        .username("u")
                        .email("u@gmail.com")
                        .password("p") // 원래는 서비스에서 인코딩하고
                        .role("USER") // 원래는 서비스에서 넣어줘야되는데 귀찮아서 일단 넣어
                .build());
        System.out.println(u1);
//        User f1 = userRepository.findByUsername("u");
//        System.out.println(f1);
    }

}