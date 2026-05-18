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
 * 지부(Chapter) - 애그리거트 루트
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>기수(Generation)의 생명주기를 따른다.</li>
 *   <li>지부 아래에 여러 학교(School)가 소속된다.
 *       {@link ChapterSchool} 매핑 엔티티로 관계를 표현한다.</li>
 *   <li>지부 단위로 서비스가 독립적으로 동작할 수 있으므로 별도 애그리거트로 분리했다.
 *       (예: 지부별 공지, 지부별 통계 조회 등)</li>
 *   <li>School을 OneToMany로 포함하지 않는 이유:
 *       지부 조회 시 매번 소속 학교 전체를 로드하는 것은 불필요하며,
 *       학교 목록이 필요한 경우 QueryRepository에서 직접 조회한다.</li>
 * </ul>
 *
 * <h3>조직 계층 내 위치</h3>
 * <pre>
 * Generation
 *   └── Chapter (this) --generationId--&gt; Generation
 *         └── School --chapterId--&gt; Chapter
 * </pre>
 */
@Entity
@Table(name = "shoong_chapter")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Chapter extends BaseEntity {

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

    @Builder
    private Chapter(Long generationId, String name) {
        this.generationId = generationId;
        this.name = name;
    }
}
