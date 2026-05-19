package com.umc.product.adapter.in.web;

import com.umc.product.adapter.in.web.dto.BranchApiResponse;
import com.umc.product.adapter.in.web.dto.SchoolApiResponse;
import com.umc.product.application.port.in.GetBranchesByGenerationQuery;
import com.umc.product.application.port.in.GetSchoolsByBranchQuery;
import com.umc.product.application.port.in.dto.BranchResponse;
import com.umc.product.application.port.in.dto.SchoolResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 지부 관련 REST API Controller
 */
@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
public class BranchController {

    private final GetBranchesByGenerationQuery getBranchesByGenerationQuery;
    private final GetSchoolsByBranchQuery getSchoolsByBranchQuery;

    /**
     * 특정 기수의 지부 목록 조회
     * GET /api/branches?generationId={generationId}
     */
    @GetMapping
    public List<BranchApiResponse> getBranchesByGeneration(
            @RequestParam("generationId") Long generationId
    ) {
        List<BranchResponse> responses = getBranchesByGenerationQuery.execute(generationId);

        List<BranchApiResponse> apiResponses = new ArrayList<>();
        for (BranchResponse response : responses) {
            apiResponses.add(BranchApiResponse.from(response));
        }
        return apiResponses;
    }

    /**
     * 특정 지부에 속한 학교 목록 조회
     * GET /api/branches/{branchId}/schools
     */
    @GetMapping("/{branchId}/schools")
    public List<SchoolApiResponse> getSchoolsByBranch(
            @PathVariable("branchId") Long branchId
    ) {
        List<SchoolResponse> responses = getSchoolsByBranchQuery.execute(branchId);

        List<SchoolApiResponse> apiResponses = new ArrayList<>();
        for (SchoolResponse response : responses) {
            apiResponses.add(SchoolApiResponse.from(response));
        }
        return apiResponses;
    }
}
