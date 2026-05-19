package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.StudyGroupResponse;

import java.util.List;

//내가 관리할 수 있는 스터디 그룹 목록 조회
public interface GetManageableStudyGroupsQuery {
    List<StudyGroupResponse> execute(Long userId);
}