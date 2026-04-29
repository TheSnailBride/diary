package com.example.diary_analysis.service;

import com.example.diary_analysis.dto.MemberDTO;
import com.example.diary_analysis.entity.MemberEntity;
import com.example.diary_analysis.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public void save(MemberDTO memberDTO) {
        // 비밀번호 BCrypt 암호화 후 저장
        memberDTO.setPassword(passwordEncoder.encode(memberDTO.getPassword()));
        MemberEntity memberEntity = MemberEntity.toMemberEntity(memberDTO);
        memberRepository.save(memberEntity);
    }

    public MemberDTO login(MemberDTO memberDTO) {
        Optional<MemberEntity> byMemberStudent = memberRepository.findByStudentId(memberDTO.getStudentId());
        if (byMemberStudent.isPresent()) {
            MemberEntity memberEntity = byMemberStudent.get();
            // BCrypt 비교 (평문 vs 해시)
            if (passwordEncoder.matches(memberDTO.getPassword(), memberEntity.getPassword())) {
                return MemberDTO.toMemberDTO(memberEntity);
            }
        }
        return null;
    }
}
