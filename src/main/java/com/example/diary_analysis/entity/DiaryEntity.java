package com.example.diary_analysis.entity;

import com.example.diary_analysis.dto.DiaryDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "entries")
public class DiaryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "UUID")
    private UUID id;

//    @ManyToOne
//    @JoinColumn(name = "studentId", referencedColumnName = "studentId", insertable = false, updatable = false)
//    private MemberEntity member;
    @Column(columnDefinition = "TEXT")
    private String diary;

    @Column
    private String studentId;

    @Column
    private LocalDate date;

    @Column
    private String fileName;

    @Column
    private String filePath;
    @Column
    private String task1;
    @Column
    private String task2;
    @Column
    private String task3;
    @Column
    private String task4;
    @Column
    private String task5;
    @Column
    private String emotionStatus;
    @Column
    private String emotionResponse;
    @Column
    private String songRecommendation;
    @Column
    private String actionRecommendation;
    @Column
    private int score;

    public static DiaryEntity tosaveEntity(DiaryDTO diaryDTO){
        DiaryEntity diaryEntity = new DiaryEntity();
        diaryEntity.setStudentId(diaryDTO.getStudentId());
        diaryEntity.setDate(diaryDTO.getDate());
        diaryEntity.setDiary(diaryDTO.getDiary());
        diaryEntity.setFileName(diaryDTO.getFileName());
        diaryEntity.setFilePath(diaryDTO.getFilePath());
        diaryEntity.setTask1(diaryDTO.getTask1());
        diaryEntity.setTask2(diaryDTO.getTask2());
        diaryEntity.setTask3(diaryDTO.getTask3());
        diaryEntity.setTask4(diaryDTO.getTask4());

        diaryEntity.setEmotionStatus(diaryDTO.getEmotionStatus());
        diaryEntity.setEmotionResponse(diaryDTO.getEmotionResponse());
        diaryEntity.setSongRecommendation(diaryDTO.getSongRecommendation());
        diaryEntity.setActionRecommendation(diaryDTO.getActionRecommendation());
        diaryEntity.setScore(diaryDTO.getScore());
        return diaryEntity;
    }
}
