package com.umc.product.shoong.application.port.in.query.dto;

import com.umc.product.shoong.domain.Generation;
import java.time.LocalDate;

public record GenerationInfo(
        Long id,
        LocalDate startDate,
        LocalDate endDate,
        boolean isActive
) {

    public static GenerationInfo from(Generation generation) {
        return new GenerationInfo(
                generation.getId(),
                generation.getStartDate(),
                generation.getEndDate(),
                generation.isActive()
        );
    }
}
