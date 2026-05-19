package com.umc.product.adapter.out.persistence;

import com.umc.product.domain.model.StudyGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * 스터디 그룹 Spring Data JPA Repository
 */
public interface StudyGroupJpaRepository extends JpaRepository<StudyGroup, Long> {

    /**
     * memberIds 컬렉션에 특정 userId가 포함된 스터디 그룹 조회
     * @ElementCollection으로 저장된 memberIds를 JOIN하여 검색
     */
    @Query("SELECT sg FROM StudyGroup sg JOIN sg.memberIds m WHERE m = :userId")
    List<StudyGroup> findByMemberId(@Param("userId") Long userId);

    /**
     * partLeaderIds 컬렉션에 특정 userId가 포함된 스터디 그룹 조회
     */
    @Query("SELECT sg FROM StudyGroup sg JOIN sg.partLeaderIds p WHERE p = :userId")
    List<StudyGroup> findByPartLeaderId(@Param("userId") Long userId);

    /**
     * 특정 기수에 속한 스터디 그룹 목록 조회
     */
    List<StudyGroup> findByGenerationId(Long generationId);

    /**
     * 특정 지부에 속한 스터디 그룹 목록 조회
     * StudyGroup에 branchId가 없으므로 schoolId를 기준으로 조회하려면 별도 처리 필요.
     * 현재는 generationId와 schoolId를 함께 사용하는 방식으로 지부 필터링은 서비스 계층에서 처리
     */
    List<StudyGroup> findBySchoolId(Long schoolId);
}
