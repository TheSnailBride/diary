package com.example.diary_analysis.repository;

import com.example.diary_analysis.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
    Optional<MemberEntity> findByStudentId(String studentID);
}