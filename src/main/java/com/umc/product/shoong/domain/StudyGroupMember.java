package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import com.umc.product.shoong.domain.enums.StudyGroupRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
 * 스터디그룹 멤버(StudyGroupMember) - StudyGroup 애그리거트 내부 엔티티
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>StudyGroup 애그리거트의 내부 엔티티로, 독립적으로 생성/삭제되지 않는다.</li>
 *   <li>항상 StudyGroup.addMember()를 통해서만 추가된다.</li>
 *   <li>challengerId는 challenger 도메인의 엔티티를 참조하므로 ID만 저장한다.
 *       (크로스 도메인 참조 규칙: 다른 도메인 Entity 직접 참조 금지)</li>
 *   <li>역할(role)은 LEADER/MEMBER로 구분하며, 한 스터디그룹에 다수의 LEADER가 존재할 수 있다.</li>
 * </ul>
 */
@Entity
@Table(name = "shoong_study_group_member")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StudyGroupMember extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 소속 스터디그룹. 같은 애그리거트 내부이므로 직접 참조. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "study_group_id", nullable = false)
    private StudyGroup studyGroup;

    /**
     * 챌린저 ID. challenger 도메인 엔티티를 참조.
     * 크로스 도메인이므로 ID로만 참조하며, 필요시 GetChallengerUseCase로 조회.
     */
    @Column(nullable = false)
    private Long challengerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StudyGroupRole role;

    @Builder
    private StudyGroupMember(Long challengerId, StudyGroupRole role) {
        this.challengerId = challengerId;
        this.role = role;
    }

    /**
     * StudyGroup.addMember()에서 호출. 양방향 관계 동기화용.
     * 패키지 접근 제한으로 외부에서 직접 호출 방지.
     */
    void assignStudyGroup(StudyGroup studyGroup) {
        this.studyGroup = studyGroup;
    }
}
