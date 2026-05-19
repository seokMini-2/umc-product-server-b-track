package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.BranchResponse;

import java.util.List;

//특정 기수의 지부 목록 조회
public interface GetBranchesByGenerationQuery {
    List<BranchResponse> execute(Long generationId);
}