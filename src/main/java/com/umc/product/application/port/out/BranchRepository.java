package com.umc.product.application.port.out;

import com.umc.product.domain.model.Branch;

import java.util.List;
import java.util.Optional;

public interface BranchRepository {
    List<Branch> findByGenerationId(Long generationId);
    Optional<Branch> findById(Long id);
}