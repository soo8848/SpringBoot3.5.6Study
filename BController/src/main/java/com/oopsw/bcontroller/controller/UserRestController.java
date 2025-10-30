package com.oopsw.bcontroller.controller;

import com.oopsw.bcontroller.dto.ResultResponse;
import com.oopsw.bcontroller.dto.UserUpdateResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

//api/user
@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/users")
    public String getUser() {
        return "getUser";
    }

    @PostMapping("/users")
    public String updateUser() {
        //insert같은 대용량 데이터 건네 줄 때 쓰이는 post
        ArrayList<String> list = new ArrayList<>();
        list.add("post1");
        list.add("post2");
        list.add("post3");
        return list.toString();
    }

    @DeleteMapping("/users")
    public String deleteUser() {
        return "{\"deleteUser\" :  "+ "\"삭제되었습니다.\"}"; //json 형태 권장
    }

    @PutMapping("/users")
    public ResponseEntity<UserUpdateResponse> putUser() {
        UserUpdateResponse response
                = new UserUpdateResponse("jeon", "update ok");
        //생성자에 넘기던 .body로 넘기던 눈에 보이는 json에는 없지만 json으로 넘기고 있음.

//        return new ResponseEntity<>(response, HttpStatus.OK); //이 방법도 있고
        return ResponseEntity.status(HttpStatus.OK) //책 스프링3 188p에서 쓴 방법.
                .body(response); // 뭘 쓰든 일관성 있게 알게 쓰자.

        // @RestController 기본 반환값이 JSON로 되어있고 스프링FW에 이미 JackSon 라이브러리가 이미 포함되어 있음.
//        Spring Boot에서는 REST API를 쉽게 만들 수 있도록 기본적으로 HTTP 메시지 변환기(HttpMessageConverter)를 내장
//        객체 → JSON, JSON → 객체 변환에 Jackson 라이브러리를 사용
//        따라서 @RestController에서 객체를 반환(ResponseEntity)하면 자동으로 JSON으로 변환됨.

    }
    @GetMapping("/members")
    public ArrayList<String> getMember() {
        ArrayList<String> list = new ArrayList<>();
//        list.add("member_1");
//        list.add("member_2");
//        list.add("member_3");
// Get은 데이터가 있어도 없어도 오류날 상황이 없음. 리스트에 .add을 안써도 []자체는 반환함.
        return list; // ResponseEntity.ok를 굳이 안써도 200 OK가 뜸.
    }

    @PostMapping("/members")
//    public Boolean postMember(HttpServletRequest request) {
    public Map<String,Boolean> postMember(HttpServletRequest request) {
        Map<String,Boolean> map = new HashMap<>();
        //회원가입 DBMS코드가 있다치고.
        if (request.getParameter("member_id") == null) {
            map.put("result",false);
        } else {
            map.put("result",true);
        }
        return map;
    }
    @DeleteMapping("/members/{memberId}") //api/member/soo8848/
    public ResultResponse deleteMember(@PathVariable String memberId) { // @PathVariable 숨기기
//        if (memberId == null) {
//            ResultResponse.builder().result("실패했다.").build();
//        } //브라우저는 null을 반환하지 않으므로 필요없는 코드
        return ResultResponse.builder()
                .result("성공했다.")
                .build();
    }
}