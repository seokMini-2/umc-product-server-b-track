package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.GenerationResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 기수 API 응답 DTO (Web Adapter 계층)
 * LocalDate를 String으로 변환하여 JSON 응답에 맞게 제공
 */
@Getter
@AllArgsConstructor
public class GenerationApiResponse {
    private Long id;
    private String name;
    private String startDate;  // "2024-03-01" 형식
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
