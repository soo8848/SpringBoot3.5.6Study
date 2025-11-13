package com.oopsw.duser.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> { // 옛날에는 그냥 CrudRepository를 상속받았는데 페이징PagingAndSortingRepository 떄문에 JPA를 쓰는 것.
//    boolean findByUsername(String username);
//    boolean findByEmail(String email);

    User findByUsername(String username); // 커스텀 쿼리 메서드
    User findByEmail(String email);       // 커스텀 쿼리 메서드
}
