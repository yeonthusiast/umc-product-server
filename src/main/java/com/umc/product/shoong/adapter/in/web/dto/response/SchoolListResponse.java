package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.SchoolSummaryInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "학교 목록 응답")
public record SchoolListResponse(
        @Schema(description = "학교 목록")
        List<SchoolItem> schools
) {

    public static SchoolListResponse from(List<SchoolSummaryInfo> infos) {
        List<SchoolItem> items = infos.stream()
                .map(SchoolItem::from)
                .toList();
        return new SchoolListResponse(items);
    }

    @Schema(description = "학교 정보")
    public record SchoolItem(
            @Schema(description = "학교 ID", example = "1")
            Long id,
            @Schema(description = "학교명", example = "한양대학교")
            String name,
            @Schema(description = "축약명", example = "ERICA")
            String nickname
    ) {

        public static SchoolItem from(SchoolSummaryInfo info) {
            return new SchoolItem(
                    info.id(),
                    info.name(),
                    info.nickname()
            );
        }
    }
}
