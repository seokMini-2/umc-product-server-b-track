package com.umc.product.application.service;

import com.umc.product.application.port.in.GetBranchesByGenerationQuery;
import com.umc.product.application.port.in.dto.BranchResponse;
import com.umc.product.application.port.out.BranchRepository;
import com.umc.product.application.port.out.BranchSchoolRepository;
import com.umc.product.domain.model.Branch;
import com.umc.product.domain.model.BranchSchool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 특정 기수의 지부 목록 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetBranchesByGenerationQueryService implements GetBranchesByGenerationQuery {

    private final BranchRepository branchRepository;
    private final BranchSchoolRepository branchSchoolRepository;

    @Override
    public List<BranchResponse> execute(Long generationId) {
        // 1. 해당 기수의 지부 목록 조회
        List<Branch> branches = branchRepository.findByGenerationId(generationId);

        // 2. 각 지부에 대해 소속 학교 수 계산 후 DTO 생성
        List<BranchResponse> responses = new ArrayList<>();
        for (Branch branch : branches) {
            // 해당 지부에 속한 학교 목록 조회
            List<BranchSchool> branchSchools = branchSchoolRepository.findByBranchId(branch.getId());
            int schoolCount = branchSchools.size();

            responses.add(new BranchResponse(
                    branch.getId(),
                    branch.getName(),
                    branch.getDescription(),
                    schoolCount
            ));
        }
        return responses;
    }
}
