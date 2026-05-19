package com.umc.product.adapter.out.persistence;

import com.umc.product.domain.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 지부 Spring Data JPA Repository
 */
public interface BranchJpaRepository extends JpaRepository<Branch, Long> {

    /**
     * 특정 기수에 속한 지부 목록 조회
     */
    List<Branch> findByGenerationId(Long generationId);
}
