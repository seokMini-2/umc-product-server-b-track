package com.umc.product.application.service;

import com.umc.product.application.port.in.GetStudyGroupDetailQuery;
import com.umc.product.application.port.in.dto.StudyGroupDetailResponse;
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
 * 특정 스터디 그룹 상세 정보 조회 UseCase 구현체
 * 파트장/스터디원의 상세 정보(이름, 소속 학교)는 User 도메인과 미연동 상태이므로 임시 처리
 */
@Component
@RequiredArgsConstructor
public class GetStudyGroupDetailQueryService implements GetStudyGroupDetailQuery {

    private final StudyGroupRepository studyGroupRepository;
    private final SchoolRepository schoolRepository;

    @Override
    public StudyGroupDetailResponse execute(Long studyGroupId) {
        // 1. 스터디 그룹 조회
        StudyGroup studyGroup = studyGroupRepository.findById(studyGroupId)
                .orElseThrow(() -> new IllegalArgumentException("스터디 그룹을 찾을 수 없습니다. studyGroupId=" + studyGroupId));

        // 2. 소속 학교 정보 조회
        StudyGroupDetailResponse.SchoolInfo schoolInfo = null;
        Optional<School> schoolOptional = schoolRepository.findById(studyGroup.getSchoolId());
        if (schoolOptional.isPresent()) {
            School school = schoolOptional.get();
            schoolInfo = new StudyGroupDetailResponse.SchoolInfo(school.getId(), school.getName());
        }

        // 3. 파트장 목록 생성 (User 도메인 미연동 - userId만 제공)
        List<StudyGroupDetailResponse.MemberInfo> partLeaders = new ArrayList<>();
        for (Long partLeaderId : studyGroup.getPartLeaderIds()) {
            // 실제 서비스에서는 User 도메인에서 이름/학교를 조회해야 함
            partLeaders.add(new StudyGroupDetailResponse.MemberInfo(
                    partLeaderId,
                    null,   // 이름 미연동
                    null    // 학교 미연동
            ));
        }

        // 4. 스터디원 목록 생성 (User 도메인 미연동 - userId만 제공)
        List<StudyGroupDetailResponse.MemberInfo> members = new ArrayList<>();
        for (Long memberId : studyGroup.getMemberIds()) {
            members.add(new StudyGroupDetailResponse.MemberInfo(
                    memberId,
                    null,   // 이름 미연동
                    null    // 학교 미연동
            ));
        }

        return new StudyGroupDetailResponse(
                studyGroup.getId(),
                studyGroup.getName(),
                studyGroup.getDescription(),
                schoolInfo,
                partLeaders,
                members
        );
    }
}
