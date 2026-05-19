package com.umc.product.application.service;

import com.umc.product.application.port.in.GetCurrentGenerationQuery;
import com.umc.product.application.port.in.dto.GenerationResponse;
import com.umc.product.application.port.out.GenerationRepository;
import com.umc.product.domain.model.Generation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 현재 기수 조회 UseCase 구현체
 */
@Component
@RequiredArgsConstructor
public class GetCurrentGenerationQueryService implements GetCurrentGenerationQuery {

    private final GenerationRepository generationRepository;

    @Override
    public GenerationResponse execute() {
        // 1. 현재 기수 조회
        Generation generation = generationRepository.findCurrentGeneration()
                .orElseThrow(() -> new IllegalStateException("현재 활동중인 기수가 없습니다"));

        // 2. DTO 변환 후 반환
        return toResponse(generation);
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
