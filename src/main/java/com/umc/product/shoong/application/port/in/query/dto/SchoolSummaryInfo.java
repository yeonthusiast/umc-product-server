package com.umc.product.shoong.application.port.in.query.dto;

import com.umc.product.shoong.domain.School;

public record SchoolSummaryInfo(
        Long id,
        String name,
        String nickname
) {

    public static SchoolSummaryInfo from(School school) {
        return new SchoolSummaryInfo(
                school.getId(),
                school.getName(),
                school.getNickname()
        );
    }
}
