package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.GenerationInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "현재 기수 정보")
public record GenerationResponse(
        @Schema(description = "기수 ID", example = "1")
        Long id,
        @Schema(description = "시작일", example = "2025-03-01")
        LocalDate startDate,
        @Schema(description = "종료일", example = "2025-08-31")
        LocalDate endDate
) {

    public static GenerationResponse from(GenerationInfo info) {
        return new GenerationResponse(
                info.id(),
                info.startDate(),
                info.endDate()
        );
    }
}
