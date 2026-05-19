package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.SchoolResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 학교 목록 API 응답 DTO (Web Adapter 계층)
 */
@Getter
@AllArgsConstructor
public class SchoolApiResponse {
    private Long id;
    private String name;
    private String abbreviation;

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static SchoolApiResponse from(SchoolResponse response) {
        return new SchoolApiResponse(
                response.getId(),
                response.getName(),
                response.getAbbreviation()
        );
    }
}
