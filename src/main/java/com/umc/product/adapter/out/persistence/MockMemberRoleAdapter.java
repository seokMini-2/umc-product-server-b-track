package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.LoadMemberRolePort;
import com.umc.product.domain.model.MemberRole;
import org.springframework.stereotype.Component;

/**
 * 임시 MemberRole 조회 구현체 (Mock)
 * 실제 운영 시에는 User/Member 도메인과 연동하여 교체해야 함
 *
 * userId별 역할 매핑 (테스트용):
 * - userId 1: 총괄단
 * - userId 2: 회장단 (schoolId=1)
 * - userId 3: 지부장 (branchId=1)
 * - 나머지: 일반 챌린저 (schoolId=1)
 */
@Component
public class MockMemberRoleAdapter implements LoadMemberRolePort {

    @Override
    public MemberRole loadMemberRole(Long userId, Long generationId) {
        if (userId.equals(1L)) {
            // 총괄단
            return new MemberRole(
                    userId, generationId,
                    true,   // isExecutiveBoard
                    false,  // isCentralOperation
                    MemberRole.CentralDepartment.NONE,
                    null,   // branchId
                    false,  // isBranchLeader
                    null,   // schoolId
                    false   // isSchoolPresident
            );
        } else if (userId.equals(2L)) {
            // 회장단 (schoolId=1)
            return new MemberRole(
                    userId, generationId,
                    false,
                    false,
                    MemberRole.CentralDepartment.NONE,
                    null,
                    false,
                    1L,     // schoolId
                    true    // isSchoolPresident
            );
        } else if (userId.equals(3L)) {
            // 지부장 (branchId=1)
            return new MemberRole(
                    userId, generationId,
                    false,
                    false,
                    MemberRole.CentralDepartment.NONE,
                    1L,     // branchId
                    true,   // isBranchLeader
                    null,
                    false
            );
        } else {
            // 일반 챌린저 (schoolId=1)
            return new MemberRole(
                    userId, generationId,
                    false,
                    false,
                    MemberRole.CentralDepartment.NONE,
                    null,
                    false,
                    1L,
                    false
            );
        }
    }
}
