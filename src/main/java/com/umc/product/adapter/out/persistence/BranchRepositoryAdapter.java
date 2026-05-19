package com.umc.product.adapter.out.persistence;

import com.umc.product.application.port.out.BranchRepository;
import com.umc.product.domain.model.Branch;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * BranchRepository Port 구현체 (Persistence Adapter)
 */
@Component
@RequiredArgsConstructor
public class BranchRepositoryAdapter implements BranchRepository {

    private final BranchJpaRepository jpaRepository;

    @Override
    public List<Branch> findByGenerationId(Long generationId) {
        return jpaRepository.findByGenerationId(generationId);
    }

    @Override
    public Optional<Branch> findById(Long id) {
        return jpaRepository.findById(id);
    }
}
