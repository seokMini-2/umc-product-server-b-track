package com.umc.product.domain.model;

import jakarta.persistence.*;
import lombok.Getter;

/**
 * 학교 링크(SchoolLink) Entity
 * 학교의 외부 링크 정보 (예: 인스타그램, 홈페이지 등)
 */
@Getter
@Entity
public class SchoolLink {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private School school;  // 소속 학교

    private String linkType;  // 링크 종류 (예: "INSTAGRAM", "HOMEPAGE")
    private String url;       // 링크 주소

}
