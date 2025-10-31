package com.oopsw.cjpa.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Entity
//회원 정보 - 아이디, 포인트
public class Members {
    @Id
    private String memberId;
    private int point;
}
