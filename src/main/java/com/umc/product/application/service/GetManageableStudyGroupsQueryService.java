package com.umc.product.application.service;

import com.umc.product.application.port.in.GetManageableStudyGroupsQuery;
import com.umc.product.application.port.in.dto.StudyGroupResponse;
import com.umc.product.application.port.out.GenerationRepository;
import com.umc.product.application.port.out.LoadMemberRolePort;
import com.umc.product.application.port.out.SchoolRepository;
import com.umc.product.application.port.out.StudyGroupRepository;
import com.umc.product.domain.model.Generation;
import com.umc.product.domain.model.MemberRole;
import com.umc.product.domain.model.School;
import com.umc.product.domain.model.StudyGroup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * 내가 관리할 수 있는 스터디 그룹 목록 조회 UseCase 구현체
 *
 * 관리 가능 조건:
 * 1. 내가 파트장인 스터디 그룹
 * 2. 회장단이면 같은 학교의 모든 스터디 그룹
 * 3. 지부장이면 해당 지부의 모든 스터디 그룹
 * 4. 중앙운영사무국 또는 총괄단이면 현재 기수의 모든 스터디 그룹
 */
@Component
@RequiredArgsConstructor
public class GetManageableStudyGroupsQueryService implements GetManageableStudyGroupsQuery {

    private final StudyGroupRepository studyGroupRepository;
    private final GenerationRepository generationRepository;
    private final SchoolRepository schoolRepository;
    private final LoadMemberRolePort loadMemberRolePort;

    @Override
    public List<StudyGroupResponse> execute(Long userId) {
        // 1. 현재 기수 조회
        Generation currentGeneration = generationRepository.findCurrentGeneration()
                .orElseThrow(() -> new IllegalStateException("현재 활동중인 기수가 없습니다"));

        // 2. 사용자 역할 조회
        MemberRole role = loadMemberRolePort.loadMemberRole(userId, currentGeneration.getId());

        // 3. 역할에 따라 관리 가능한 스터디 그룹 목록 수집
        List<StudyGroup> manageableGroups = new ArrayList<>();

        if (role.isExecutiveBoard() || role.isCentralOperation()) {
            // 3-1. 총괄단 또는 중앙운영사무국: 현재 기수의 모든 스터디 그룹
            manageableGroups.addAll(studyGroupRepository.findByGenerationId(currentGeneration.getId()));

        } else if (role.isBranchLeader() && role.getBranchId() != null) {
            // 3-2. 지부장: 해당 지부의 모든 스터디 그룹
            manageableGroups.addAll(studyGroupRepository.findByBranchId(role.getBranchId()));

        } else if (role.isSchoolPresident() && role.getSchoolId() != null) {
            // 3-3. 회장단: 같은 학교의 모든 스터디 그룹
            manageableGroups.addAll(studyGroupRepository.findBySchoolId(role.getSchoolId()));

        } else {
            // 3-4. 파트장: 내가 파트장인 스터디 그룹
            manageableGroups.addAll(studyGroupRepository.findByPartLeaderId(userId));
        }

        // 4. 중복 제거 (Set으로 ID 관리)
        Set<Long> uniqueIds = new HashSet<>();
        List<StudyGroup> uniqueGroups = new ArrayList<>();
        for (StudyGroup group : manageableGroups) {
            if (uniqueIds.add(group.getId())) {
                uniqueGroups.add(group);
            }
        }

        // 5. DTO 변환 후 반환
        List<StudyGroupResponse> responses = new ArrayList<>();
        for (StudyGroup group : uniqueGroups) {
            responses.add(toResponse(group));
        }
        return responses;
    }

    /**
     * StudyGroup Entity를 StudyGroupResponse DTO로 변환
     */
    private StudyGroupResponse toResponse(StudyGroup group) {
        String schoolName = "알 수 없음";
        Optional<School> schoolOptional = schoolRepository.findById(group.getSchoolId());
        if (schoolOptional.isPresent()) {
            schoolName = schoolOptional.get().getName();
        }

        return new StudyGroupResponse(
                group.getId(),
                group.getName(),
                schoolName,
                group.getMemberIds().size()
        );
    }
}
