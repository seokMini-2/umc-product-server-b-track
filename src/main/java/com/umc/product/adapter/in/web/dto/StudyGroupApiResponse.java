package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.StudyGroupResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 스터디 그룹 목록 API 응답 DTO (Web Adapter 계층)
 */
@Getter
@AllArgsConstructor
public class StudyGroupApiResponse {
    private Long id;
    private String name;
    private String schoolName;
    private int memberCount;

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static StudyGroupApiResponse from(StudyGroupResponse response) {
        return new StudyGroupApiResponse(
                response.getId(),
                response.getName(),
                response.getSchoolName(),
                response.getMemberCount()
        );
    }
}
