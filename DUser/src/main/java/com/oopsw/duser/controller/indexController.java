package com.oopsw.duser.controller;

import com.oopsw.duser.service.UserService;
import com.oopsw.duser.service.UserVo;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@RequiredArgsConstructor
@Controller
public class indexController {

    private final UserService userService;

    @GetMapping("/")
    @ResponseBody
    public String index() {
        return "index";
    }

    @GetMapping("/admin")
    @ResponseBody
    public String admin() {
        return "admin";
    }


    @GetMapping("/manager")
    @ResponseBody
    public String manager() {
        return "manager";
    }


    @GetMapping("/login")
    @ResponseBody
    public String login() {
        return "login";
    }

    @GetMapping("/loginView")
    public String loginView(Model model) {//서버가 하나일때 어떤 메모리를 넘겨줄떄는 타임리프나 머스테치가 하기 쉽다.
        if(true)
            model.addAttribute("message", "Id, pw 확인");
        return "loginView";
    }

    @GetMapping("/joinView")
    public String joinView() {
        return "joinView";
    }

    @PostMapping("/join")
    @ResponseBody
    public String join(UserRequest userRequest) {
return "결과:" + userService.join(UserVo.builder()
        .username(userRequest.getUsername())
        .password(userRequest.getPassword())
        .email(userRequest.getEmail())
        .build());
//        return userRequest.toString();
    }
}
