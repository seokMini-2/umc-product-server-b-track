package com.umc.product.application.port.out;

import com.umc.product.domain.model.School;

import java.util.List;
import java.util.Optional;

public interface SchoolRepository {
    Optional<School> findById(Long id);
    List<School> findByBranchId(Long branchId);  // BranchSchool 조인 필요
}