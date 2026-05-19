package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.StudyGroupDetailResponse;

//특정 스터디 그룹 정보 조회
public interface GetStudyGroupDetailQuery {
    StudyGroupDetailResponse execute(Long studyGroupId);
}