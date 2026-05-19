package com.umc.product.application.service;

import com.umc.product.application.port.in.GetAllGenerationsQuery;
import com.umc.product.application.port.in.dto.GenerationResponse;
import com.umc.product.application.port.out.GenerationRepository;
import com.umc.product.domain.model.Generation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 전체 기수 목록 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetAllGenerationsQueryService implements GetAllGenerationsQuery {

    private final GenerationRepository generationRepository;

    @Override
    public List<GenerationResponse> execute() {
        // 1. 모든 기수 조회
        List<Generation> generations = generationRepository.findAll();

        // 2. Entity에서 DTO 변환
        List<GenerationResponse> responses = new ArrayList<>();
        for (Generation generation : generations) {
            responses.add(toResponse(generation));
        }
        return responses;
    }

    /**
     * Generation Entity를 GenerationResponse DTO로 변환
     */
    private GenerationResponse toResponse(Generation generation) {
        return new GenerationResponse(
                generation.getId(),
                generation.getName(),
                generation.getStartDate(),
                generation.getEndDate(),
                generation.isCurrent()
        );
    }
}
