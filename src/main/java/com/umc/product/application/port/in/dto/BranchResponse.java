package com.umc.product.application.port.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 지부 조회 UseCase 응답 DTO
 */
@Getter
@AllArgsConstructor
public class BranchResponse {
    private Long id;
    private String name;
    private String description;
    private int schoolCount;  // 지부의 소속 학교 수
}
