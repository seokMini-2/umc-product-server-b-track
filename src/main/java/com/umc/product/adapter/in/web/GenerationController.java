package com.umc.product.adapter.in.web;

import com.umc.product.adapter.in.web.dto.GenerationApiResponse;
import com.umc.product.application.port.in.GetAllGenerationsQuery;
import com.umc.product.application.port.in.GetCurrentGenerationQuery;
import com.umc.product.application.port.in.dto.GenerationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 기수 관련 REST API Controller
 */
@RestController
@RequestMapping("/api/generations")
@RequiredArgsConstructor
public class GenerationController {

    private final GetCurrentGenerationQuery getCurrentGenerationQuery;
    private final GetAllGenerationsQuery getAllGenerationsQuery;

    /**
     * 현재 활동 중인 기수 조회
     * GET /api/generations/current
     */
    @GetMapping("/current")
    public GenerationApiResponse getCurrentGeneration() {
        GenerationResponse response = getCurrentGenerationQuery.execute();
        return GenerationApiResponse.from(response);
    }

    /**
     * 전체 기수 목록 조회
     * GET /api/generations
     */
    @GetMapping
    public List<GenerationApiResponse> getAllGenerations() {
        List<GenerationResponse> responses = getAllGenerationsQuery.execute();

        List<GenerationApiResponse> apiResponses = new ArrayList<>();
        for (GenerationResponse response : responses) {
            apiResponses.add(GenerationApiResponse.from(response));
        }
        return apiResponses;
    }
}
