package com.example.diary_analysis.entity;

import com.example.diary_analysis.dto.MemberDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;import java.util.List;


@Entity
@Getter
@Setter
@Table(name="users")
public class MemberEntity {
    @Id
    @Column(unique = true)
    private String studentId;

    @Column
    private String name;

    @Column
    private String password;
//    @OneToMany(mappedBy = "member")
//    private List<DiaryEntity> diaries;
    public static MemberEntity toMemberEntity(MemberDTO memberDTO){
        MemberEntity memberEntity = new MemberEntity();
        memberEntity.setName(memberDTO.getName());
        memberEntity.setPassword(memberDTO.getPassword());
        memberEntity.setStudentId(memberDTO.getStudentId());
        return memberEntity;
    }
}
