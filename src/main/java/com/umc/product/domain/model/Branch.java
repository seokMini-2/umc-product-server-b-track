package com.umc.product.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

/**
 * 지부(Branch) Entity
 * 기수마다 생성되는 지역 단위 조직 (예: ERICA 지부)
 */
@Getter
@Entity
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long generationId;   // 소속 기수 ID
    private String name;         // 지부명 (예: "ERICA 지부")
    private String description;  // 지부 설명

}
