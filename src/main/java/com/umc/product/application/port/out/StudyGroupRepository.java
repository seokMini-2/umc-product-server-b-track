package com.umc.product.application.port.out;

import com.umc.product.domain.model.StudyGroup;

import java.util.List;
import java.util.Optional;

/**
 * 스터디 그룹 저장소 Port
 */
public interface StudyGroupRepository {
    Optional<StudyGroup> findById(Long id);
    List<StudyGroup> findByMemberId(Long userId);
    List<StudyGroup> findByPartLeaderId(Long userId);
    List<StudyGroup> findByGenerationId(Long generationId);
    List<StudyGroup> findByBranchId(Long branchId);
    List<StudyGroup> findBySchoolId(Long schoolId);
}
