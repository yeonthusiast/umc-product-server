package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 스터디 일정(StudySchedule) - StudyGroup 애그리거트 내부 엔티티
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>StudyGroup 애그리거트의 내부 엔티티로, 독립적으로 생성/삭제되지 않는다.</li>
 *   <li>항상 StudyGroup.addSchedule()를 통해서만 추가된다.</li>
 *   <li>커리큘럼의 주차(week)별로 생성되며, 해당 주차의 스터디 진행을 나타낸다.</li>
 *   <li>스터디 일정의 참여자는 schedule 도메인에서 관리한다.
 *       schedule 도메인은 이 엔티티의 ID를 참조하여 참여자를 추적한다.</li>
 * </ul>
 */
@Entity
@Table(name = "shoong_study_schedule")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StudySchedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 소속 스터디그룹. 같은 애그리거트 내부이므로 직접 참조. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "study_group_id", nullable = false)
    private StudyGroup studyGroup;

    /** 커리큘럼 주차 번호. */
    @Column(nullable = false)
    private int week;

    @Builder
    private StudySchedule(int week) {
        this.week = week;
    }

    /**
     * StudyGroup.addSchedule()에서 호출. 양방향 관계 동기화용.
     * 패키지 접근 제한으로 외부에서 직접 호출 방지.
     */
    void assignStudyGroup(StudyGroup studyGroup) {
        this.studyGroup = studyGroup;
    }
}
