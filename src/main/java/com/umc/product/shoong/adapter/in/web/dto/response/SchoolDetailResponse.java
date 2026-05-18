package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.SchoolDetailInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "학교 상세 응답")
public record SchoolDetailResponse(
        @Schema(description = "학교 ID", example = "1")
        Long id,
        @Schema(description = "학교명", example = "한양대학교")
        String name,
        @Schema(description = "설명")
        String description,
        @Schema(description = "축약명", example = "ERICA")
        String nickname,
        @Schema(description = "링크 목록")
        List<LinkItem> links,
        @Schema(description = "참여 기수 이력")
        List<GenerationItem> generations
) {

    public static SchoolDetailResponse from(SchoolDetailInfo info) {
        List<LinkItem> linkItems = info.links().stream()
                .map(LinkItem::from)
                .toList();
        List<GenerationItem> generationItems = info.generations().stream()
                .map(GenerationItem::from)
                .toList();
        return new SchoolDetailResponse(
                info.id(),
                info.name(),
                info.description(),
                info.nickname(),
                linkItems,
                generationItems
        );
    }

    @Schema(description = "링크 정보")
    public record LinkItem(
            @Schema(description = "링크 ID", example = "1")
            Long id,
            @Schema(description = "링크 제목", example = "공식 인스타그램")
            String title,
            @Schema(description = "URL", example = "https://instagram.com/umc_example")
            String url,
            @Schema(description = "링크 타입", example = "INSTAGRAM")
            String linkType
    ) {

        public static LinkItem from(SchoolDetailInfo.SchoolLinkInfo info) {
            return new LinkItem(
                    info.id(),
                    info.title(),
                    info.url(),
                    info.linkType().name()
            );
        }
    }

    @Schema(description = "참여 기수 정보")
    public record GenerationItem(
            @Schema(description = "기수 ID", example = "1")
            Long generationId,
            @Schema(description = "시작일", example = "2025-03-01")
            LocalDate startDate,
            @Schema(description = "종료일", example = "2025-08-31")
            LocalDate endDate,
            @Schema(description = "지부 ID", example = "1")
            Long chapterId,
            @Schema(description = "지부명", example = "서울")
            String chapterName
    ) {

        public static GenerationItem from(SchoolDetailInfo.GenerationHistoryItem info) {
            return new GenerationItem(
                    info.generationId(),
                    info.startDate(),
                    info.endDate(),
                    info.chapterId(),
                    info.chapterName()
            );
        }
    }
}
