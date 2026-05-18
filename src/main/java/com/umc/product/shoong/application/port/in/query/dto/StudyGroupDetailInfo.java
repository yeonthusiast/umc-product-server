package com.umc.product.shoong.application.port.in.query.dto;

import java.util.List;

public record StudyGroupDetailInfo(
        Long id,
        Long generationId,
        String name,
        List<StudyGroupMemberInfo> leaders,
        List<StudyGroupMemberInfo> members,
        List<StudyScheduleInfo> schedules
) {

    public record StudyGroupMemberInfo(
            Long studyGroupMemberId,
            Long challengerId,
            Long memberId,
            String memberName,
            String profileImageUrl
    ) {
    }

    public record StudyScheduleInfo(
            Long id,
            int week
    ) {
    }
}
