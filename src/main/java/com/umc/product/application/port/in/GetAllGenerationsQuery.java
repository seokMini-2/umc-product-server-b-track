package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.GenerationResponse;

import java.util.List;

//전체 기수 목록 조회
public interface GetAllGenerationsQuery {
    List<GenerationResponse> execute();
}