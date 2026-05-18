package com.umc.product.shoong.application.port.in.query.dto;

import com.umc.product.shoong.domain.Chapter;

public record ChapterInfo(
        Long id,
        Long generationId,
        String name
) {

    public static ChapterInfo from(Chapter chapter) {
        return new ChapterInfo(
                chapter.getId(),
                chapter.getGenerationId(),
                chapter.getName()
        );
    }
}
