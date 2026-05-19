package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.BranchResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 지부 API 응답 DTO (Web Adapter 계층)
 */
@Getter
@AllArgsConstructor
public class BranchApiResponse {
    private Long id;
    private String name;
    private String description;
    private int schoolCount;

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static BranchApiResponse from(BranchResponse response) {
        return new BranchApiResponse(
                response.getId(),
                response.getName(),
                response.getDescription(),
                response.getSchoolCount()
        );
    }
}
