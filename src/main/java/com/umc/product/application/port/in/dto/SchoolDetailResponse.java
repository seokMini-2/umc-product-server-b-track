package com.umc.product.application.port.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

/**
 * 학교 상세 조회 UseCase 응답 DTO
 */
@Getter
@AllArgsConstructor
public class SchoolDetailResponse {
    private Long id;
    private String name;
    private String abbreviation;
    private String description;
    private List<LinkInfo> links;
    private List<GenerationInfo> participatedGenerations;  // 그동안 참여했던 기수들

    /**
     * 학교 링크 정보, 근데 링크가 왜 있어야 하는지,,? 대표 인스타 이런거 때문인갑요
     */
    @Getter
    @AllArgsConstructor
    public static class LinkInfo {
        private String type;
        private String url;
    }

    /**
     * 학교가 참여한 기수 정보
     */
    @Getter
    @AllArgsConstructor
    public static class GenerationInfo {
        private Long generationId;
        private String generationName;
        private String branchName;
    }
}
