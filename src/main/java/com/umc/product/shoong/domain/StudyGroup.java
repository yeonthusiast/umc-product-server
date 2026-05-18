package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import com.umc.product.shoong.domain.enums.StudyGroupRole;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 스터디그룹(StudyGroup) - 애그리거트 루트
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>기수(Generation)의 생명주기를 따른다. 매 기수마다 새로 구성된다.</li>
 *   <li>StudyGroupMember는 스터디그룹에 종속된 내부 엔티티이므로
 *       애그리거트 내부에 포함한다.
 *       → {@code CascadeType.ALL + orphanRemoval = true}로 생명주기를 함께 관리.</li>
 *   <li>멤버 추가/조회 같은 도메인 로직은 StudyGroup을 통해서만 수행한다.
 *       (애그리거트 루트를 통한 일관성 보장)</li>
 * </ul>
 *
 * <h3>애그리거트 경계</h3>
 * <pre>
 * [StudyGroup 애그리거트]
 *   StudyGroup (Root)
 *     ├── StudyGroupMember (내부 엔티티, StudyGroup과 생명주기 공유)
 *     └── StudySchedule (내부 엔티티, 주차별 스터디 일정)
 *
 * [외부 참조]
 *   StudyGroup --generationId--&gt; Generation (ID 참조)
 *   StudyGroupMember --challengerId--&gt; Challenger 도메인 (ID 참조, 크로스 도메인)
 *   StudySchedule ← schedule 도메인에서 ID 참조하여 참여자 관리
 * </pre>
 */
@Entity
@Table(name = "shoong_study_group")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StudyGroup extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 소속 기수 ID.
     * Generation 애그리거트와는 별도 트랜잭션 경계이므로 ID로만 참조한다.
     */
    @Column(nullable = false)
    private Long generationId;

    @Column(nullable = false)
    private String name;

    /**
     * 스터디그룹 멤버 목록.
     * StudyGroup 애그리거트 내부 엔티티로, StudyGroup이 삭제되면 함께 삭제된다.
     */
    @OneToMany(mappedBy = "studyGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StudyGroupMember> members = new ArrayList<>();

    /**
     * 주차별 스터디 일정 목록.
     * StudyGroup 애그리거트 내부 엔티티로, StudyGroup이 삭제되면 함께 삭제된다.
     * 일정별 참여자는 schedule 도메인에서 관리한다.
     */
    @OneToMany(mappedBy = "studyGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StudySchedule> schedules = new ArrayList<>();

    @Builder
    private StudyGroup(Long generationId, String name) {
        this.generationId = generationId;
        this.name = name;
    }

    /**
     * 멤버를 스터디그룹에 추가한다.
     * 애그리거트 루트를 통해서만 멤버 추가가 가능하도록 강제.
     */
    public void addMember(StudyGroupMember member) {
        members.add(member);
        member.assignStudyGroup(this);
    }

    /**
     * 스터디 일정을 추가한다.
     * 애그리거트 루트를 통해서만 일정 추가가 가능하도록 강제.
     */
    public void addSchedule(StudySchedule schedule) {
        schedules.add(schedule);
        schedule.assignStudyGroup(this);
    }

    /** LEADER 역할의 멤버(담당 파트장)만 반환한다. */
    public List<StudyGroupMember> getLeaders() {
        return members.stream()
                .filter(m -> m.getRole() == StudyGroupRole.LEADER)
                .toList();
    }

    /** MEMBER 역할의 멤버(스터디원)만 반환한다. (LEADER 제외) */
    public List<StudyGroupMember> getRegularMembers() {
        return members.stream()
                .filter(m -> m.getRole() == StudyGroupRole.MEMBER)
                .toList();
    }
}
