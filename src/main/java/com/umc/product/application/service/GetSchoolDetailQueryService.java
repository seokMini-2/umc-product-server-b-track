package com.umc.product.application.service;

import com.umc.product.application.port.in.GetSchoolDetailQuery;
import com.umc.product.application.port.in.dto.SchoolDetailResponse;
import com.umc.product.application.port.out.BranchRepository;
import com.umc.product.application.port.out.BranchSchoolRepository;
import com.umc.product.application.port.out.GenerationRepository;
import com.umc.product.application.port.out.SchoolRepository;
import com.umc.product.domain.model.Branch;
import com.umc.product.domain.model.BranchSchool;
import com.umc.product.domain.model.Generation;
import com.umc.product.domain.model.School;
import com.umc.product.domain.model.SchoolLink;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 특정 학교 상세 정보 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetSchoolDetailQueryService implements GetSchoolDetailQuery {

    private final SchoolRepository schoolRepository;
    private final BranchSchoolRepository branchSchoolRepository;
    private final GenerationRepository generationRepository;
    private final BranchRepository branchRepository;

    @Override
    public SchoolDetailResponse execute(Long schoolId) {
        // 1. 학교 기본 정보 조회
        School school = schoolRepository.findById(schoolId)
                .orElseThrow(() -> new IllegalArgumentException("학교를 찾을 수 없습니다. schoolId=" + schoolId));

        // 2. 학교 링크 목록 변환
        List<SchoolDetailResponse.LinkInfo> linkInfos = new ArrayList<>();
        for (SchoolLink link : school.getLinks()) {
            linkInfos.add(new SchoolDetailResponse.LinkInfo(
                    link.getLinkType(),
                    link.getUrl()
            ));
        }

        // 3. 이 학교가 참여한 기수 목록 조회 (BranchSchool 테이블 기준)
        List<BranchSchool> branchSchools = branchSchoolRepository.findBySchoolId(schoolId);

        List<SchoolDetailResponse.GenerationInfo> generationInfos = new ArrayList<>();
        for (BranchSchool branchSchool : branchSchools) {
            // 기수 정보 조회
            Optional<Generation> generationOptional = generationRepository.findById(branchSchool.getGenerationId());
            if (generationOptional.isEmpty()) {
                continue;
            }
            Generation generation = generationOptional.get();

            // 지부 정보 조회
            String branchName = "알 수 없음";
            Optional<Branch> branchOptional = branchRepository.findById(branchSchool.getBranchId());
            if (branchOptional.isPresent()) {
                branchName = branchOptional.get().getName();
            }

            generationInfos.add(new SchoolDetailResponse.GenerationInfo(
                    generation.getId(),
                    generation.getName(),
                    branchName
            ));
        }

        return new SchoolDetailResponse(
                school.getId(),
                school.getName(),
                school.getAbbreviation(),
                school.getDescription(),
                linkInfos,
                generationInfos
        );
    }
}
