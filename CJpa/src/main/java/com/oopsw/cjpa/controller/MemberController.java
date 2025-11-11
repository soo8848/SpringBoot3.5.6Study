package com.oopsw.cjpa.controller;

import com.oopsw.cjpa.vo.MemberVO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MemberController {
    @GetMapping("/member")
    public String member(Model model) {
        // 서비스에서 필요한 데이터 메모리에 전달
        model.addAttribute("name", "한글로수8848");
        return "member";
    }

    @GetMapping("/member2")
    public String member2(@RequestParam String name, Model model) {
        model.addAttribute("name",name+"입니다.");
        model.addAttribute("user", new MemberVO(name, 100));
        return "member2";
    }

    @GetMapping("/link")
    public String link(Model model) {
         model.addAttribute("p1","data1");
         model.addAttribute("p2","data2");
        return "link";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", new ArrayList<>(List.of("사과","배","포도")));
//        model.addAttribute("list", List.of("사과","배","포도"));
        return "list";
    }
}
