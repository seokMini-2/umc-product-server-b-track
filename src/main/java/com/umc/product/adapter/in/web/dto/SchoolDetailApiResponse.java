package com.umc.product.adapter.in.web.dto;

import com.umc.product.application.port.in.dto.SchoolDetailResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 학교 상세 API 응답 DTO (Web Adapter 계층)
 */
@Getter
@AllArgsConstructor
public class SchoolDetailApiResponse {
    private Long id;
    private String name;
    private String abbreviation;
    private String description;
    private List<LinkInfo> links;
    private List<GenerationInfo> participatedGenerations;

    /**
     * 링크 정보
     */
    @Getter
    @AllArgsConstructor
    public static class LinkInfo {
        private String type;
        private String url;
    }

    /**
     * 참여 기수 정보
     */
    @Getter
    @AllArgsConstructor
    public static class GenerationInfo {
        private Long generationId;
        private String generationName;
        private String branchName;
    }

    /**
     * UseCase DTO -> API DTO 변환
     */
    public static SchoolDetailApiResponse from(SchoolDetailResponse response) {
        // 링크 목록 변환
        List<LinkInfo> linkInfos = new ArrayList<>();
        for (SchoolDetailResponse.LinkInfo link : response.getLinks()) {
            linkInfos.add(new LinkInfo(link.getType(), link.getUrl()));
        }

        // 참여 기수 목록 변환
        List<GenerationInfo> generationInfos = new ArrayList<>();
        for (SchoolDetailResponse.GenerationInfo gen : response.getParticipatedGenerations()) {
            generationInfos.add(new GenerationInfo(
                    gen.getGenerationId(),
                    gen.getGenerationName(),
                    gen.getBranchName()
            ));
        }

        return new SchoolDetailApiResponse(
                response.getId(),
                response.getName(),
                response.getAbbreviation(),
                response.getDescription(),
                linkInfos,
                generationInfos
        );
    }
}
