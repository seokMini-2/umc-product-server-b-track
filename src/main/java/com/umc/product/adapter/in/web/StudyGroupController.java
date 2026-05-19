package com.umc.product.adapter.in.web;

import com.umc.product.adapter.in.web.dto.StudyGroupApiResponse;
import com.umc.product.adapter.in.web.dto.StudyGroupDetailApiResponse;
import com.umc.product.application.port.in.GetManageableStudyGroupsQuery;
import com.umc.product.application.port.in.GetMyStudyGroupsQuery;
import com.umc.product.application.port.in.GetStudyGroupDetailQuery;
import com.umc.product.application.port.in.dto.StudyGroupDetailResponse;
import com.umc.product.application.port.in.dto.StudyGroupResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 스터디 그룹 관련 REST API Controller
 */
@RestController
@RequestMapping("/api/study-groups")
@RequiredArgsConstructor
public class StudyGroupController {

    private final GetMyStudyGroupsQuery getMyStudyGroupsQuery;
    private final GetManageableStudyGroupsQuery getManageableStudyGroupsQuery;
    private final GetStudyGroupDetailQuery getStudyGroupDetailQuery;

    /**
     * 내가 속한 스터디 그룹 목록 조회
     * GET /api/study-groups/my?userId={userId}
     */
    @GetMapping("/my")
    public List<StudyGroupApiResponse> getMyStudyGroups(
            @RequestParam("userId") Long userId
    ) {
        List<StudyGroupResponse> responses = getMyStudyGroupsQuery.execute(userId);

        List<StudyGroupApiResponse> apiResponses = new ArrayList<>();
        for (StudyGroupResponse response : responses) {
            apiResponses.add(StudyGroupApiResponse.from(response));
        }
        return apiResponses;
    }

    /**
     * 내가 관리할 수 있는 스터디 그룹 목록 조회
     * GET /api/study-groups/manageable?userId={userId}
     */
    @GetMapping("/manageable")
    public List<StudyGroupApiResponse> getManageableStudyGroups(
            @RequestParam("userId") Long userId
    ) {
        List<StudyGroupResponse> responses = getManageableStudyGroupsQuery.execute(userId);

        List<StudyGroupApiResponse> apiResponses = new ArrayList<>();
        for (StudyGroupResponse response : responses) {
            apiResponses.add(StudyGroupApiResponse.from(response));
        }
        return apiResponses;
    }

    /**
     * 특정 스터디 그룹 상세 정보 조회
     * GET /api/study-groups/{studyGroupId}
     */
    @GetMapping("/{studyGroupId}")
    public StudyGroupDetailApiResponse getStudyGroupDetail(
            @PathVariable("studyGroupId") Long studyGroupId
    ) {
        StudyGroupDetailResponse response = getStudyGroupDetailQuery.execute(studyGroupId);
        return StudyGroupDetailApiResponse.from(response);
    }
}
