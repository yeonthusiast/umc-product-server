package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 지부-학교 매핑(ChapterSchool) - 기수별 소속 관계를 나타내는 엔티티
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>"이 기수의 이 지부에 이 학교가 소속된다"는 관계를 표현한다.</li>
 *   <li>Chapter가 이미 generationId를 가지므로,
 *       ChapterSchool은 chapterId만으로도 어떤 기수인지 유추할 수 있다.</li>
 *   <li>School은 영속 마스터 데이터이고, Chapter는 기수 종속이므로,
 *       두 애그리거트 사이의 관계를 별도 엔티티로 분리했다.</li>
 *   <li>Chapter/School 어느 쪽 애그리거트에도 포함시키지 않는 이유:
 *       두 독립 애그리거트 간의 관계이며, 어느 한쪽에 종속되지 않기 때문.
 *       서비스 계층에서 생성/삭제를 관리한다.</li>
 * </ul>
 *
 * <h3>관계 구조</h3>
 * <pre>
 * Chapter (기수 종속) ←--chapterId-- ChapterSchool --schoolId--→ School (영속)
 *   └── generationId → Generation
 *
 * 예) 10기-FE지부-동국대, 9기-베텔기우스지부-동국대 → 같은 School, 다른 ChapterSchool 레코드
 * </pre>
 */
@Entity
@Table(name = "shoong_chapter_school")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChapterSchool extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 소속 지부 ID.
     * Chapter는 기수 종속이므로, 이 값으로 기수 정보도 유추 가능.
     */
    @Column(nullable = false)
    private Long chapterId;

    /**
     * 소속 학교 ID.
     * School은 영속 마스터 데이터로, 기수와 무관하게 존재.
     */
    @Column(nullable = false)
    private Long schoolId;

    @Builder
    private ChapterSchool(Long chapterId, Long schoolId) {
        this.chapterId = chapterId;
        this.schoolId = schoolId;
    }
}
