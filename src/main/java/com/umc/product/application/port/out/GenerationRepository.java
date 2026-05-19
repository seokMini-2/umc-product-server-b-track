package com.umc.product.application.port.out;

import com.umc.product.domain.model.Generation;

import java.util.List;
import java.util.Optional;

public interface GenerationRepository {
    Optional<Generation> findCurrentGeneration();
    List<Generation> findAll();
    Optional<Generation> findById(Long id);
}