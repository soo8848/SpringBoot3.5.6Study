package com.oopsw.duser.service;

import lombok.*;

import java.security.Timestamp;

@Getter
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserVo {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String role;
    private Timestamp createdAt;
}
