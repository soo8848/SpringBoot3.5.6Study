package com.oopsw.duser.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"password"})
public class UserRequest {
    private String username;
    private String password;
    private String email;
    private String role; // 이건 시스템이 정해준다.
}