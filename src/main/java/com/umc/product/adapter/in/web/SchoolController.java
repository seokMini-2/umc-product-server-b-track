package com.umc.product.adapter.in.web;

import com.umc.product.adapter.in.web.dto.SchoolDetailApiResponse;
import com.umc.product.application.port.in.GetSchoolDetailQuery;
import com.umc.product.application.port.in.dto.SchoolDetailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 학교 관련 REST API Controller
 */
@RestController
@RequestMapping("/api/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final GetSchoolDetailQuery getSchoolDetailQuery;

    /**
     * 특정 학교 상세 정보 조회
     * GET /api/schools/{schoolId}
     */
    @GetMapping("/{schoolId}")
    public SchoolDetailApiResponse getSchoolDetail(
            @PathVariable("schoolId") Long schoolId
    ) {
        SchoolDetailResponse response = getSchoolDetailQuery.execute(schoolId);
        return SchoolDetailApiResponse.from(response);
    }
}
