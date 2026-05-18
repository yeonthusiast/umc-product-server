package com.umc.product.shoong.application.port.in.query.dto;

import com.umc.product.shoong.domain.School;
import com.umc.product.shoong.domain.SchoolLink;
import com.umc.product.shoong.domain.enums.SchoolLinkType;
import java.time.LocalDate;
import java.util.List;

public record SchoolDetailInfo(
        Long id,
        String name,
        String description,
        String nickname,
        List<SchoolLinkInfo> links,
        List<GenerationHistoryItem> generations
) {

    public static SchoolDetailInfo of(School school, List<GenerationHistoryItem> generations) {
        List<SchoolLinkInfo> linkInfos = school.getLinks().stream()
                .map(SchoolLinkInfo::from)
                .toList();
        return new SchoolDetailInfo(
                school.getId(),
                school.getName(),
                school.getDescription(),
                school.getNickname(),
                linkInfos,
                generations
        );
    }

    public record SchoolLinkInfo(
            Long id,
            String title,
            String url,
            SchoolLinkType linkType
    ) {

        public static SchoolLinkInfo from(SchoolLink link) {
            return new SchoolLinkInfo(
                    link.getId(),
                    link.getTitle(),
                    link.getUrl(),
                    link.getLinkType()
            );
        }
    }

    public record GenerationHistoryItem(
            Long generationId,
            LocalDate startDate,
            LocalDate endDate,
            Long chapterId,
            String chapterName
    ) {
    }
}
