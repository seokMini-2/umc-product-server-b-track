package com.umc.product.application.port.in;

import com.umc.product.application.port.in.dto.GenerationResponse;

//현재 기수 조회
public interface GetCurrentGenerationQuery {
    GenerationResponse execute();
}
