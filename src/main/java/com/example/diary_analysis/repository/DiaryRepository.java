package com.example.diary_analysis.repository;

import com.example.diary_analysis.entity.DiaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiaryRepository extends JpaRepository<DiaryEntity, Long> {
    Optional<DiaryEntity> findByDateAndStudentId(LocalDate date, String studentId);
    List<DiaryEntity> findByStudentId(String studentId);

}
