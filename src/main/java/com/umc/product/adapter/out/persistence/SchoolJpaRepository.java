package com.umc.product.adapter.out.persistence;

import com.umc.product.domain.model.School;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 학교 Spring Data JPA Repository
 */
public interface SchoolJpaRepository extends JpaRepository<School, Long> {
    // 기본 JPA 메서드(findById, findAll 등)만 사용
}
