package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import com.umc.product.shoong.exception.ShoongDomainException;
import com.umc.product.shoong.exception.ShoongErrorCode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 기수(Generation) - 애그리거트 루트
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>organization 도메인 전체의 시간 축(temporal axis) 역할을 한다.</li>
 *   <li>CentralOffice, Chapter, StudyGroup은 기수의 생명주기와 함께 생성/폐기된다.</li>
 *   <li>School, Directorate는 기수와 무관한 영속 마스터 데이터이다.
 *       학교가 특정 기수에 참여하는지는 {@link ChapterSchool} 매핑으로 표현한다.</li>
 *   <li>하위 조직(Chapter 등)은 별도 애그리거트로 분리하고 generationId로만 참조한다.
 *       이유: 서비스가 학교/지부/기수 각 단위에서 독립적으로 동작하므로,
 *       Generation을 로드할 때 하위 전체를 끌어오는 것은 불필요하다.</li>
 * </ul>
 *
 * <h3>조직 계층 구조</h3>
 * <pre>
 * Generation (기수)
 *   ├── CentralOffice (중앙운영사무국) - 기수당 1개
 *   ├── Chapter (지부) - 기수당 N개
 *   │     └── ChapterSchool → School (영속 마스터 데이터, 기수별 소속 매핑)
 *   └── StudyGroup (스터디그룹) - 기수당 N개
 *         └── StudySchedule (스터디 일정) - 주차별
 * </pre>
 */
@Entity
@Table(name = "shoong_generation")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Generation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Builder
    private Generation(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        validatePeriod();
    }

    /**
     * 현재 날짜 기준으로 활동 중인 기수인지 확인한다.
     */
    public boolean isActive() {
        LocalDate now = LocalDate.now();
        return !now.isBefore(startDate) && !now.isAfter(endDate);
    }

    private void validatePeriod() {
        if (!startDate.isBefore(endDate)) {
            throw new ShoongDomainException(ShoongErrorCode.INVALID_GENERATION_PERIOD);
        }
    }
}
