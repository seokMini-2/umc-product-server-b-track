package com.umc.product.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 회원 역할(MemberRole) Value Object
 * 특정 기수에서 회원이 맡고 있는 역할 정보
 */
@Getter
@RequiredArgsConstructor
public class MemberRole {
    private final Long userId;
    private final Long generationId;

    // 상위 조직 역할
    private final boolean isExecutiveBoard;        // 총괄단
    private final boolean isCentralOperation;      // 중앙운영사무국 (운영국 또는 교육국)
    private final CentralDepartment centralDept;   // OPERATION(운영국), EDUCATION(교육국), NONE

    // 지부 역할
    private final Long branchId;                   // 소속 지부 (없으면 null)
    private final boolean isBranchLeader;          // 지부장 여부

    // 학교 역할
    private final Long schoolId;                   // 소속 학교 (없으면 null)
    private final boolean isSchoolPresident;       // 회장단 여부

    public enum CentralDepartment {
        OPERATION,   // 운영국
        EDUCATION,   // 교육국
        NONE
    }
}
