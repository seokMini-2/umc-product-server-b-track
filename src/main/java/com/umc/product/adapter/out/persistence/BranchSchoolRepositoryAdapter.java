package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.BranchSchoolRepository;
import com.umc.product.domain.model.BranchSchool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * BranchSchoolRepository Port 구현체 (Persistence Adapter)
 */
@Component
@RequiredArgsConstructor
public class BranchSchoolRepositoryAdapter implements BranchSchoolRepository {

    private final BranchSchoolJpaRepository jpaRepository;

    @Override
    public List<BranchSchool> findByBranchId(Long branchId) {
        return jpaRepository.findByBranchId(branchId);
    }

    @Override
    public List<BranchSchool> findBySchoolId(Long schoolId) {
        return jpaRepository.findBySchoolId(schoolId);
    }
}
