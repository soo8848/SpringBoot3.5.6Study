package com.oopsw.bcontroller.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.UnsupportedEncodingException;

@Controller
public class UserController {

    @GetMapping("/")
    @ResponseBody
    public String index() {
        return "/ root 이도류";
    }

    @GetMapping("/user") // request 랑 response랑 동시에 다 되고 있음.
    @ResponseBody //문자열 그대로 넘겨주겠다 라는 뜻.
    public String user() {
        return "<h2> user h2</h2>";
    }

    @GetMapping("/view")//model객체는 뷰 에서 딱히 받을 데이터는 없지만 응답 데이터를 상황에 따라서 다르게 주고 싶을때도 쓰임.
    public String view(Model model) { // 데이터 임시 저장 객체 (view가 렌더링될때 참고될 객체임) <- 메모리에 request하는건 별로 안좋은 방법이니 이렇게 하자. 세션쓰거나 model쓰거나
        model.addAttribute("message", "Hi!Hi~~ there");
        return "view"; //spring.mvc.view.suffix=.jsp 로 해서 이제 .html 확장명은 뷰리졸브가 못찾음.
    }
    // 장점: 속도가 빠르다.
    // 파라미터에 키값이 노출되어 있음. -> ? 뒤에 데이터 노출이 되면 안됨. -> 공격의 대상이 될 수 있다. -> URL 암호화(인코딩)
    //http://127.0.0.1:5432/request?point=100&name=shap
    //우리는 기존 프로젝트에서 <<interface>>Action으로 디폴트 값으로 HttpServletRequest request를 인자값으로 해놨음. 그래서 넘어오는 값이 있든 없든 매개인자값을 넣어둠.
    @GetMapping("/request") // 입력값이 없어도 단순 목록 띄우기 처럼 request에는 넘어오는 값이 있겠구나~
    public String request(HttpServletRequest request,Model model , HttpSession session) { //Model을 안써도 되는 상황
        String name=request.getParameter("name");
        //Integer 오류해결 ?point=100
        String pointStr = request.getParameter("point");
        int point = pointStr != null ? Integer.parseInt(pointStr) : 0; // 기본값 0

        //service - 필요없으면 dao연결
        request.setAttribute("requestResult", name);
        //or 위에것처럼 넘기거나 밑에처럼 뷰로 넘기거나
        model.addAttribute("modelResult", point);
        session.setAttribute("loginUser", "홍길동"); // 세션에 상태 저장

        return "request"; // jsp
    }
}
