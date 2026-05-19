package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.BranchSchoolRepository;
import com.umc.product.application.port.out.StudyGroupRepository;
import com.umc.product.domain.model.BranchSchool;
import com.umc.product.domain.model.StudyGroup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * StudyGroupRepository Port 구현체 (Persistence Adapter)
 */
@Component
@RequiredArgsConstructor
public class StudyGroupRepositoryAdapter implements StudyGroupRepository {

    private final StudyGroupJpaRepository jpaRepository;
    private final BranchSchoolRepository branchSchoolRepository;

    @Override
    public Optional<StudyGroup> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<StudyGroup> findByMemberId(Long userId) {
        return jpaRepository.findByMemberId(userId);
    }

    @Override
    public List<StudyGroup> findByPartLeaderId(Long userId) {
        return jpaRepository.findByPartLeaderId(userId);
    }

    @Override
    public List<StudyGroup> findByGenerationId(Long generationId) {
        return jpaRepository.findByGenerationId(generationId);
    }

    @Override
    public List<StudyGroup> findByBranchId(Long branchId) {
        // 1. 해당 지부에 속한 학교 ID 목록 조회
        List<BranchSchool> branchSchools = branchSchoolRepository.findByBranchId(branchId);
        Set<Long> schoolIds = new HashSet<>();
        for (BranchSchool branchSchool : branchSchools) {
            schoolIds.add(branchSchool.getSchoolId());
        }

        // 2. 해당 학교들의 스터디 그룹 목록 수집
        List<StudyGroup> result = new ArrayList<>();
        for (Long schoolId : schoolIds) {
            result.addAll(jpaRepository.findBySchoolId(schoolId));
        }
        return result;
    }

    @Override
    public List<StudyGroup> findBySchoolId(Long schoolId) {
        return jpaRepository.findBySchoolId(schoolId);
    }
}
