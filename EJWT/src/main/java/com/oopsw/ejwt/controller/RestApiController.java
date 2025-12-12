package com.oopsw.ejwt.controller;

import com.oopsw.ejwt.service.UserService;
import com.oopsw.ejwt.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class RestApiController {

    @Autowired
    private UserService userService;

    @GetMapping("main")
    public Map<String,String> main() {return Map.of("message","MainData");}

    @PostMapping("join")
    public ResponseEntity<Map<String,String>> join(@RequestBody UserVo userVo) {
//        log.info("Joining user {}", userVo);


        if(userService.join(userVo))
            return ResponseEntity.ok(Map.of("message","Join Ok"));

        return ResponseEntity.badRequest().body(Map.of("message","Join Error"));
    }

    @GetMapping("/api/jwt/user")
    public Map<String, String> getJwtUser(Authentication authentication) {//어썰티케이션에 개인정보가 담겨져있음
        return Map.of("message","user="+authentication);
    }
    @GetMapping("/api/jwt/manager")
    public Map<String, String> getJwtManger(Authentication authentication) {//어썰티케이션에 개인정보가 담겨져있음
        return Map.of("message","manger="+authentication);
    }
    @GetMapping("/api/jwt/admin")
    public Map<String, String> getJwtAdmin(Authentication authentication) {//어썰티케이션에 개인정보가 담겨져있음
        return Map.of("message","admin="+authentication);
    }
}
