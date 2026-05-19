package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.StudyGroupResponse;

import java.util.List;

// 내가 속한 스터디 그룹 조회
public interface GetMyStudyGroupsQuery {
    List<StudyGroupResponse> execute(Long userId);
}
