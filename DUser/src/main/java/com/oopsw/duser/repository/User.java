package com.oopsw.duser.repository;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.sql.Timestamp;

//@Builder는 "기본 생성자"를 만들지 않아요
//Lombok의 @Builder는 내부적으로
//"모든 필드를 받는 생성자"를 호출할 뿐,
//기본 생성자(User()) 를 새로 만들진 않습니다.

//@Entity(JPA)는 “기본 생성자”가 필요하고,
//@Builder(Lombok)는 “모든 인자를 받는 생성자”가 필요하기 때문.

@ToString
@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@AllArgsConstructor // 이렇게만 구성해주면 밑에 명시적으로 표현해준것과 동일한 표현.
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id; //ERD의 핵심은 엔티티가 관계를 맺어서 설계를 그리는 것이였다. 이름 앞에다가. 누구의 아이디인지를 명시. 마이크로소프트 단위로 돌아가는걸 테이블이 하나라면 엔티티도 하나로 돌아가게된다. 독립적으로 이루어지면 그 안에 관계가 의미가 없어지니 나만 알면되는거지 다른 사람한테 폴인 키로 넘어갈 필요가없다. 나중에 연결고리로 사용할때 중요한의미를 담고 있는거지. 지금은 큰 의미가 없다.
    //제약조건. 의미를 다 부여
    private String username;
    private String password;
    private String email; // 유니크로 해논게 아니라서 오류가 절대 안난다. 유일한 값일거 같지만 현실적으로 유일하다는건 없는 경우가 많다.
    private String role; //ROLE_USER, ROLE_ADMIN ... 요런 애들이 들어가지는 것이다.
    @CreationTimestamp
    private Timestamp createdAt;

//    @Builder //명시적으로 표현해주기.
//    public User(String username, String password, String email, String role) {
//        this.username = username;
//        this.password = password;
//        this.email = email;
//        this.role = role;
//    }

}