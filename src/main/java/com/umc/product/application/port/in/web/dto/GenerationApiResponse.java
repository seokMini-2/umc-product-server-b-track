package com.umc.product.application.port.in.web.dto;

import com.umc.product.application.port.in.dto.GenerationResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 기수 API 응답 DTO
 * UseCase DTO를 REST API 응답 형식으로 변환
 */
@Getter
@AllArgsConstructor
public class GenerationApiResponse {
    private Long id;
    private String name;
    private String startDate;
    private String endDate;
    private boolean isCurrent;

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static GenerationApiResponse from(GenerationResponse response) {
        return new GenerationApiResponse(
                response.getId(),
                response.getName(),
                response.getStartDate().toString(),
                response.getEndDate().toString(),
                response.isCurrent()
        );
    }
}
