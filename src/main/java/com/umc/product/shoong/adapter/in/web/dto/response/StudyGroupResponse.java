package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.StudyGroupSummaryInfo;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "내 스터디그룹 응답")
public record StudyGroupResponse(
        @Schema(description = "스터디그룹 ID", example = "1")
        Long id,
        @Schema(description = "기수 ID", example = "1")
        Long generationId,
        @Schema(description = "스터디그룹명", example = "Spring 심화 스터디")
        String name
) {

    public static StudyGroupResponse from(StudyGroupSummaryInfo info) {
        return new StudyGroupResponse(
                info.id(),
                info.generationId(),
                info.name()
        );
    }
}
