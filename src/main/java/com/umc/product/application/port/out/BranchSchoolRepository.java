package com.umc.product.application.port.out;

import com.umc.product.domain.model.BranchSchool;

import java.util.List;

public interface BranchSchoolRepository {
    List<BranchSchool> findByBranchId(Long branchId);
    List<BranchSchool> findBySchoolId(Long schoolId);
}