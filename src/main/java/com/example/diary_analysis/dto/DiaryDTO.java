package com.example.diary_analysis.dto;

import com.example.diary_analysis.entity.DiaryEntity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class DiaryDTO {
    private String studentId;
    private LocalDate date;
    private String diary;
    private String fileName;
    private String filePath;
    private String task1;
    private String task2;
    private String task3;
    private String task4;
    private String task5;
    private String emotionStatus;
    private String emotionResponse;
    private String songRecommendation;
    private String actionRecommendation;
    private int score;
    public static DiaryDTO toDiaryDTO(DiaryEntity diaryEntity){
        DiaryDTO diaryDTO=new DiaryDTO();
        diaryDTO.setStudentId(diaryEntity.getStudentId());
        diaryDTO.setDate(diaryEntity.getDate());
        diaryDTO.setDiary(diaryEntity.getDiary());
        diaryDTO.setFileName(diaryEntity.getFileName());
        diaryDTO.setFilePath(diaryEntity.getFilePath());
        diaryDTO.setSongRecommendation(diaryEntity.getSongRecommendation());
        diaryDTO.setActionRecommendation(diaryEntity.getActionRecommendation());
        diaryDTO.setEmotionResponse(diaryEntity.getEmotionResponse());
        diaryDTO.setScore(diaryDTO.getScore());
        diaryDTO.setTask1(diaryEntity.getTask1());
        diaryDTO.setTask2(diaryEntity.getTask2());
        diaryDTO.setTask3(diaryEntity.getTask3());
        diaryDTO.setTask4(diaryEntity.getTask4());




        return diaryDTO;
    }
}