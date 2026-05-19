package com.umc.product.adapter.out.persistence;

import com.umc.product.domain.model.BranchSchool;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 지부-학교 매핑 Spring Data JPA Repository
 */
public interface BranchSchoolJpaRepository extends JpaRepository<BranchSchool, Long> {

    /**
     * 특정 지부에 속한 매핑 목록 조회
     */
    List<BranchSchool> findByBranchId(Long branchId);

    /**
     * 특정 학교가 참여한 매핑 목록 조회 (기수별 참여 이력)
     */
    List<BranchSchool> findBySchoolId(Long schoolId);
}
