package com.umc.product.application.port.out;

import com.umc.product.domain.model.MemberRole;

/**
 * 회원 역할 조회 Port (외부 도메인 연동)
 */
public interface LoadMemberRolePort {
    MemberRole loadMemberRole(Long userId, Long generationId);
}
