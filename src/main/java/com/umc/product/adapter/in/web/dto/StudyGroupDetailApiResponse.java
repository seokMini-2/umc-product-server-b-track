package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.StudyGroupDetailResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 스터디 그룹 상세 API 응답 DTO (Web Adapter 계층)
 */
@Getter
@AllArgsConstructor
public class StudyGroupDetailApiResponse {
    private Long id;
    private String name;
    private String description;
    private SchoolInfo school;
    private List<MemberInfo> partLeaders;
    private List<MemberInfo> members;

    /**
     * 소속 학교 정보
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
        private String schoolName;
    }

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static StudyGroupDetailApiResponse from(StudyGroupDetailResponse response) {
        // 학교 정보 변환
        SchoolInfo schoolInfo = null;
        if (response.getSchool() != null) {
            schoolInfo = new SchoolInfo(
                    response.getSchool().getId(),
                    response.getSchool().getName()
            );
        }

        // 파트장 목록 변환
        List<MemberInfo> partLeaders = new ArrayList<>();
        for (StudyGroupDetailResponse.MemberInfo member : response.getPartLeaders()) {
            partLeaders.add(new MemberInfo(
                    member.getUserId(),
                    member.getUserName(),
                    member.getSchoolName()
            ));
        }

        // 스터디원 목록 변환
        List<MemberInfo> members = new ArrayList<>();
        for (StudyGroupDetailResponse.MemberInfo member : response.getMembers()) {
            members.add(new MemberInfo(
                    member.getUserId(),
                    member.getUserName(),
                    member.getSchoolName()
            ));
        }

        return new StudyGroupDetailApiResponse(
                response.getId(),
                response.getName(),
                response.getDescription(),
                schoolInfo,
                partLeaders,
                members
        );
    }
}
