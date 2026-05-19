package com.umc.product.application.port.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 스터디 그룹 목록 조회 UseCase 응답 DTO
 */
@Getter
@AllArgsConstructor
public class StudyGroupResponse {
    private Long id;
    private String name;
    private String schoolName;
    private int memberCount;
}
