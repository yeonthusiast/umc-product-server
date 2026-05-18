package com.umc.product.shoong.application.port.in.query;

import com.umc.product.shoong.application.port.in.query.dto.GenerationInfo;
import java.util.List;

public interface GetGenerationUseCase {

    // 현재 기수 조회
    GenerationInfo getActiveGeneration();

    // 전체 기수 목록 조회
    List<GenerationInfo> getAllGenerations();
}
