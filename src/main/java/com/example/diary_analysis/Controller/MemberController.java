package com.example.diary_analysis.Controller;

import com.example.diary_analysis.dto.DiaryDTO;
import com.example.diary_analysis.dto.MemberDTO;
import com.example.diary_analysis.service.DiaryService;
import com.example.diary_analysis.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MemberController {
    // 생성자 주입
    private final MemberService memberService;

    @GetMapping("/member")
    public String loginPage(Model model) { //로그인 페이지

        return "login";
    }

    @PostMapping("member/login") //로그인 등록
    public String login(@ModelAttribute MemberDTO memberDTO, HttpSession session){
        MemberDTO loginResult = memberService.login(memberDTO);
        if (loginResult!=null){
            session.setAttribute("name", loginResult.getName());
            session.setAttribute("studentId", loginResult.getStudentId());

            return "redirect:/";
        }else {
            return "login";
        }

    }



    @PostMapping("/member/save") //회원가입
    public String register(@ModelAttribute MemberDTO memberDTO) {
        memberService.save(memberDTO);
        return "redirect:/member";
    }

    @GetMapping("/member/logout") //로그아웃
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/member";
    }
}