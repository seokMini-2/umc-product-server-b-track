package com.umc.product.application.port.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 학교 목록 조회 UseCase 응답 DTO
 */
@Getter
@AllArgsConstructor
public class SchoolResponse {
    private Long id;
    private String name;
    private String abbreviation;// 에리카 ERICA로도.. 약어
}
