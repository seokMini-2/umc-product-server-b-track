package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.GenerationRepository;
import com.umc.product.domain.model.Generation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * GenerationRepository Port 구현체 (Persistence Adapter)
 */
@Component
@RequiredArgsConstructor
public class GenerationRepositoryAdapter implements GenerationRepository {

    private final GenerationJpaRepository jpaRepository;

    @Override
    public Optional<Generation> findCurrentGeneration() {
        return jpaRepository.findByIsCurrent(true);
    }

    @Override
    public List<Generation> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<Generation> findById(Long id) {
        return jpaRepository.findById(id);
    }
}
