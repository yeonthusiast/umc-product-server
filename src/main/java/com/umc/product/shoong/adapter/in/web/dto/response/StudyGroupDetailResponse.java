package com.umc.product.shoong.adapter.in.web.dto.response;

import com.umc.product.shoong.application.port.in.query.dto.StudyGroupDetailInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "스터디그룹 상세 응답")
public record StudyGroupDetailResponse(
        @Schema(description = "스터디그룹 ID", example = "1")
        Long id,
        @Schema(description = "기수 ID", example = "1")
        Long generationId,
        @Schema(description = "스터디그룹명", example = "Spring 심화 스터디")
        String name,
        @Schema(description = "리더 목록")
        List<MemberItem> leaders,
        @Schema(description = "멤버 목록")
        List<MemberItem> members,
        @Schema(description = "스터디 일정 목록")
        List<ScheduleItem> schedules
) {

    public static StudyGroupDetailResponse from(StudyGroupDetailInfo info) {
        List<MemberItem> leaderItems = info.leaders().stream()
                .map(MemberItem::from)
                .toList();
        List<MemberItem> memberItems = info.members().stream()
                .map(MemberItem::from)
                .toList();
        List<ScheduleItem> scheduleItems = info.schedules().stream()
                .map(ScheduleItem::from)
                .toList();
        return new StudyGroupDetailResponse(
                info.id(),
                info.generationId(),
                info.name(),
                leaderItems,
                memberItems,
                scheduleItems
        );
    }

    @Schema(description = "멤버 정보")
    public record MemberItem(
            @Schema(description = "스터디그룹 멤버 ID", example = "1")
            Long studyGroupMemberId,
            @Schema(description = "챌린저 ID", example = "1")
            Long challengerId,
            @Schema(description = "회원 ID", example = "1")
            Long memberId,
            @Schema(description = "회원 이름", example = "홍길동")
            String memberName,
            @Schema(description = "프로필 이미지 URL")
            String profileImageUrl
    ) {

        public static MemberItem from(StudyGroupDetailInfo.StudyGroupMemberInfo info) {
            return new MemberItem(
                    info.studyGroupMemberId(),
                    info.challengerId(),
                    info.memberId(),
                    info.memberName(),
                    info.profileImageUrl()
            );
        }
    }

    @Schema(description = "스터디 일정 정보")
    public record ScheduleItem(
            @Schema(description = "일정 ID", example = "1")
            Long id,
            @Schema(description = "주차", example = "1")
            int week
    ) {

        public static ScheduleItem from(StudyGroupDetailInfo.StudyScheduleInfo info) {
            return new ScheduleItem(
                    info.id(),
                    info.week()
            );
        }
    }
}
