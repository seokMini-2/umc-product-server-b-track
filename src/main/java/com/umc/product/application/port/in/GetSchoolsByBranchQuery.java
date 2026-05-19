package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.SchoolResponse;

import java.util.List;

// 특정 지부의 학교 목록 조회
public interface GetSchoolsByBranchQuery {
    List<SchoolResponse> execute(Long branchId);
}