package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
import com.umc.product.shoong.domain.enums.SchoolLinkType;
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
 * 학교 링크(SchoolLink) - School 애그리거트 내부 엔티티
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>School 애그리거트의 내부 엔티티로, 독립적으로 조회/수정되지 않는다.</li>
 *   <li>항상 School을 통해서만 접근하며, School의 생명주기를 따른다.</li>
 *   <li>School과 {@code @ManyToOne} 직접 참조를 사용하는 이유:
 *       같은 애그리거트 내부이므로 함께 로드/저장되어야 하기 때문.</li>
 *   <li>FetchType.LAZY: School → SchoolLink 방향(OneToMany)으로 접근하므로,
 *       SchoolLink에서 School을 역참조할 일은 거의 없다. 불필요한 조인 방지.</li>
 * </ul>
 */
@Entity
@Table(name = "shoong_school_link")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SchoolLink extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 소속 학교. 같은 애그리거트 내부이므로 직접 참조. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id", nullable = false)
    private School school;

    private String title;

    @Column(nullable = false)
    private String url;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SchoolLinkType linkType;

    @Builder
    private SchoolLink(String title, String url, SchoolLinkType linkType) {
        this.title = title;
        this.url = url;
        this.linkType = linkType;
    }

    /**
     * School.addLink()에서 호출. 양방향 관계 동기화용.
     * 패키지 접근 제한으로 외부에서 직접 호출 방지.
     */
    void assignSchool(School school) {
        this.school = school;
    }
}
