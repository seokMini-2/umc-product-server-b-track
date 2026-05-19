package com.umc.product.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

/**
 * 지부-학교 매핑(BranchSchool) Entity
 * 특정 기수에 어느 학교가 어느 지부에 속했는지 기록
 */
@Getter
@Entity
public class BranchSchool {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long branchId;      // 소속 지부 ID
    private Long schoolId;      // 소속 학교 ID
    private Long generationId;  // 해당 기수 ID

}
