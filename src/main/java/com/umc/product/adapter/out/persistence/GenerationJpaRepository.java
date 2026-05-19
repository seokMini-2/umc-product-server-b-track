package com.umc.product.adapter.out.persistence;

import com.umc.product.domain.model.Generation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 기수 Spring Data JPA Repository
 */
public interface GenerationJpaRepository extends JpaRepository<Generation, Long> {

    /**
     * 현재 활동 중인 기수 조회
     * isCurrent 필드가 true인 기수를 반환
     */
    Optional<Generation> findByIsCurrent(boolean isCurrent);
}
