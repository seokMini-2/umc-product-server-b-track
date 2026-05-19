package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.SchoolRepository;
import com.umc.product.domain.model.BranchSchool;
import com.umc.product.domain.model.School;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * SchoolRepository Port 구현체 (Persistence Adapter)
 */
@Component
@RequiredArgsConstructor
public class SchoolRepositoryAdapter implements SchoolRepository {

    private final SchoolJpaRepository schoolJpaRepository;
    private final BranchSchoolJpaRepository branchSchoolJpaRepository;

    @Override
    public Optional<School> findById(Long id) {
        return schoolJpaRepository.findById(id);
    }

    @Override
    public List<School> findByBranchId(Long branchId) {
        // 1. 해당 지부의 BranchSchool 목록으로 schoolId 수집
        List<BranchSchool> branchSchools = branchSchoolJpaRepository.findByBranchId(branchId);

        // 2. 각 schoolId로 School 조회
        List<School> schools = new ArrayList<>();
        for (BranchSchool branchSchool : branchSchools) {
            Optional<School> schoolOptional = schoolJpaRepository.findById(branchSchool.getSchoolId());
            if (schoolOptional.isPresent()) {
                schools.add(schoolOptional.get());
            }
        }
        return schools;
    }
}
