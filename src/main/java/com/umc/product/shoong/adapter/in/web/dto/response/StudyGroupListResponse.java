package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.StudyGroupSummaryInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "스터디그룹 목록 응답")
public record StudyGroupListResponse(
        @Schema(description = "스터디그룹 목록")
        List<StudyGroupItem> studyGroups
) {

    public static StudyGroupListResponse from(List<StudyGroupSummaryInfo> infos) {
        List<StudyGroupItem> items = infos.stream()
                .map(StudyGroupItem::from)
                .toList();
        return new StudyGroupListResponse(items);
    }

    @Schema(description = "스터디그룹 정보")
    public record StudyGroupItem(
            @Schema(description = "스터디그룹 ID", example = "1")
            Long id,
            @Schema(description = "기수 ID", example = "1")
            Long generationId,
            @Schema(description = "스터디그룹명", example = "Spring 심화 스터디")
            String name
    ) {

        public static StudyGroupItem from(StudyGroupSummaryInfo info) {
            return new StudyGroupItem(
                    info.id(),
                    info.generationId(),
                    info.name()
            );
        }
    }
}
