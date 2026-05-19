package com.umc.product.application.port.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

/**
 * 스터디 그룹 상세 조회 UseCase 응답 DTO
 */
@Getter
@AllArgsConstructor
public class StudyGroupDetailResponse {
    private Long id;
    private String name;
    private String description;
    private SchoolInfo school;
    private List<MemberInfo> partLeaders;
    private List<MemberInfo> members;

    /**
     * 스터디 그룹 소속 학교 정보
     */
    @Getter
    @AllArgsConstructor
    public static class SchoolInfo {
        private Long id;
        private String name;
    }

    /**
     * 파트장/스터디원 정보
     */
    @Getter
    @AllArgsConstructor
    public static class MemberInfo {
        private Long userId;
        private String userName;
        private String schoolName;  // 파트장/스터디원의 소속 학교
    }
}
