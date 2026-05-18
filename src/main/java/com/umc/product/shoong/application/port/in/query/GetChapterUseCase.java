package com.umc.product.shoong.application.port.in.query;

import com.umc.product.shoong.application.port.in.query.dto.ChapterInfo;
import java.util.List;

public interface GetChapterUseCase {

    // 전체 기수 목록 조회
    List<ChapterInfo> getAllByGenerationId(Long generationId);
}
