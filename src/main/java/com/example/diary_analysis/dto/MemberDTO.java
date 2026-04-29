package com.example.diary_analysis.dto;

import com.example.diary_analysis.entity.MemberEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor //자동으로 만들어줌
@ToString
public class MemberDTO {
    private String name;
    private String studentId;
    private String password;

    public static MemberDTO toMemberDTO(MemberEntity memberEntity){
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setName(memberEntity.getName());
        memberDTO.setPassword(memberEntity.getPassword());
        memberDTO.setStudentId(memberEntity.getStudentId());
        return memberDTO;
    }
}