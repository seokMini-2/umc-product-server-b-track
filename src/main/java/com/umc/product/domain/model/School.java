package com.umc.product.domain.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 학교(School) Entity
 * 마스터 데이터로 영구 보관 (기수마다 참여 여부는 BranchSchool로 관리)
 */
@Getter
@Entity
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;          // "한양대학교 ERICA"
    private String abbreviation;  // "ERICA"
    private String description;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<SchoolLink> links = new ArrayList<>();

}
