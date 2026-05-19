package com.umc.product.domain.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 스터디 그룹(StudyGroup) Entity
 * 학교 소속의 파트 단위 스터디 그룹
 */
@Getter
@Entity
public class StudyGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long generationId;    // 소속 기수 ID
    private Long schoolId;        // 기본 소속 학교 ID
    private String name;          // "웹 파트 스터디"
    private String description;

    @ElementCollection
    private List<Long> partLeaderIds = new ArrayList<>();  // 파트장들 (다른 학교 가능)

    @ElementCollection
    private List<Long> memberIds = new ArrayList<>();      // 스터디원들 (챌린저)

}
