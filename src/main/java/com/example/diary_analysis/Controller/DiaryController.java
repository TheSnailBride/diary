package com.example.diary_analysis.Controller;

import com.example.diary_analysis.dto.DiaryDTO;
import com.example.diary_analysis.service.DiaryService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("diary")
public class DiaryController {
    private final DiaryService diaryService;

    @PostMapping("/save")
    public String saveDiary(DiaryDTO diaryDTO, HttpSession session, MultipartFile file) throws IOException {
        String studentId = (String) session.getAttribute("studentId");
        diaryDTO.setStudentId(studentId);

        LocalDate date = (LocalDate) session.getAttribute("selectedDate");
        diaryDTO.setDate(date != null ? date : LocalDate.now());

        diaryService.saveDiary(diaryDTO, file);
        session.removeAttribute("selectedDate");
        return "redirect:/";
    }

    @GetMapping("/{date}")
    public String findDate(
            @PathVariable("date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            HttpSession session,
            Model model) {
        String studentId = (String) session.getAttribute("studentId");
        DiaryDTO diaryDTO = diaryService.findByDate(date, studentId);
        if (diaryDTO == null) {
            session.setAttribute("selectedDate", date);
        }
        model.addAttribute("diary", diaryDTO);
        return "home";
    }
}
