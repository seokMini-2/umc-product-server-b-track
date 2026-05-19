package com.umc.product.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

import java.time.LocalDate;

/**
 * 기수(Generation) Entity
 * UMC 활동 기간 단위 (예: 10기, 11기)
 */
@Getter
@Entity
public class Generation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;           // "10기"
    private LocalDate startDate;   // 활동 시작일
    private LocalDate endDate;     // 활동 종료일
    private boolean isCurrent;     // 현재 활동 중인 기수 여부

}
