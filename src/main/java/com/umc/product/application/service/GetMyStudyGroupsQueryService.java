package com.umc.product.application.service;

import com.umc.product.application.port.in.GetMyStudyGroupsQuery;
import com.umc.product.application.port.in.dto.StudyGroupResponse;
import com.umc.product.application.port.out.SchoolRepository;
import com.umc.product.application.port.out.StudyGroupRepository;
import com.umc.product.domain.model.School;
import com.umc.product.domain.model.StudyGroup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 내가 속한 스터디 그룹 목록 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetMyStudyGroupsQueryService implements GetMyStudyGroupsQuery {

    private final StudyGroupRepository studyGroupRepository;
    private final SchoolRepository schoolRepository;

    @Override
    public List<StudyGroupResponse> execute(Long userId) {
        // 1. 내가 멤버로 속한 스터디 그룹 조회
        List<StudyGroup> studyGroups = studyGroupRepository.findByMemberId(userId);

        // 2. 각 스터디 그룹을 DTO로 변환
        List<StudyGroupResponse> responses = new ArrayList<>();
        for (StudyGroup studyGroup : studyGroups) {
            responses.add(toResponse(studyGroup));
        }
        return responses;
    }

    /**
     * StudyGroup Entity를 StudyGroupResponse DTO로 변환
     * 학교명은 schoolId로 조회
     */
    private StudyGroupResponse toResponse(StudyGroup studyGroup) {
        // 학교명 조회
        String schoolName = "알 수 없음";
        Optional<School> schoolOptional = schoolRepository.findById(studyGroup.getSchoolId());
        if (schoolOptional.isPresent()) {
            schoolName = schoolOptional.get().getName();
        }

        return new StudyGroupResponse(
                studyGroup.getId(),
                studyGroup.getName(),
                schoolName,
                studyGroup.getMemberIds().size()
        );
    }
}
