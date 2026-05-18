package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.GenerationInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "기수 목록 응답")
public record GenerationListResponse(
        @Schema(description = "기수 목록")
        List<GenerationItem> generations
) {

    public static GenerationListResponse from(List<GenerationInfo> infos) {
        List<GenerationItem> items = infos.stream()
                .map(GenerationItem::from)
                .toList();
        return new GenerationListResponse(items);
    }

    @Schema(description = "기수 정보")
    public record GenerationItem(
            @Schema(description = "기수 ID", example = "1")
            Long id,
            @Schema(description = "시작일", example = "2025-03-01")
            LocalDate startDate,
            @Schema(description = "종료일", example = "2025-08-31")
            LocalDate endDate,
            @Schema(description = "활성 여부", example = "true")
            boolean isActive
    ) {

        public static GenerationItem from(GenerationInfo info) {
            return new GenerationItem(
                    info.id(),
                    info.startDate(),
                    info.endDate(),
                    info.isActive()
            );
        }
    }
}
