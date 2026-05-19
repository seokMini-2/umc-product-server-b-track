package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.SchoolDetailResponse;

// 특정 학교 정보 조회
public interface GetSchoolDetailQuery {
    SchoolDetailResponse execute(Long schoolId);
}