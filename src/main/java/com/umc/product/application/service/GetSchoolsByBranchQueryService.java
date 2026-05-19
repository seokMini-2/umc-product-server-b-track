package com.umc.product.application.service;

import com.umc.product.application.port.in.GetSchoolsByBranchQuery;
import com.umc.product.application.port.in.dto.SchoolResponse;
import com.umc.product.application.port.out.BranchSchoolRepository;
import com.umc.product.application.port.out.SchoolRepository;
import com.umc.product.domain.model.BranchSchool;
import com.umc.product.domain.model.School;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 특정 지부의 학교 목록 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetSchoolsByBranchQueryService implements GetSchoolsByBranchQuery {

    private final BranchSchoolRepository branchSchoolRepository;
    private final SchoolRepository schoolRepository;

    @Override
    public List<SchoolResponse> execute(Long branchId) {
        // 1. 해당 지부에 속한 BranchSchool 목록 조회
        List<BranchSchool> branchSchools = branchSchoolRepository.findByBranchId(branchId);

        // 2. 각 BranchSchool에서 schoolId로 School 조회 후 DTO 생성
        List<SchoolResponse> responses = new ArrayList<>();
        for (BranchSchool branchSchool : branchSchools) {
            Optional<School> schoolOptional = schoolRepository.findById(branchSchool.getSchoolId());
            if (schoolOptional.isPresent()) {
                School school = schoolOptional.get();
                responses.add(new SchoolResponse(
                        school.getId(),
                        school.getName(),
                        school.getAbbreviation()
                ));
            }
        }
        return responses;
    }
}
