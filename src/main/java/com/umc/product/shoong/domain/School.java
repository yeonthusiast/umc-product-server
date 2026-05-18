package com.umc.product.shoong.domain;

import com.umc.product.common.BaseEntity;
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
 * 학교(School) - 애그리거트 루트, 영속 마스터 데이터
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>기수(Generation)와 무관하게 영속하는 마스터 데이터이다.
 *       학교는 여러 기수에 걸쳐 존재하며, 특정 기수에 참여하거나 참여하지 않을 수 있다.</li>
 *   <li>특정 기수에서 어떤 지부(Chapter)에 소속되는지는 {@link ChapterSchool} 매핑 엔티티가 담당한다.
 *       기수마다 소속 지부가 달라질 수 있으므로, 학교 자체에 chapterId를 두지 않는다.</li>
 *   <li>SchoolLink는 학교 고유의 외부 링크(인스타그램, 웹사이트 등)로,
 *       기수와 무관하게 유지되는 정보이므로 School 애그리거트 내부에 포함한다.
 *       → {@code CascadeType.ALL + orphanRemoval = true}로 생명주기를 함께 관리.</li>
 * </ul>
 *
 * <h3>애그리거트 경계</h3>
 * <pre>
 * [School 애그리거트 - 영속 마스터 데이터]
 *   School (Root)
 *     └── SchoolLink (내부 엔티티, School과 생명주기 공유)
 *
 * [기수별 소속 관계는 외부 매핑으로 처리]
 *   ChapterSchool --schoolId--&gt; School (ID 참조)
 * </pre>
 */
@Entity
@Table(name = "shoong_school")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class School extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    /** 축약형 이름 (예: 한양대학교 ERICA → "ERICA") */
    private String nickname;

    /**
     * 학교 관련 외부 링크 목록.
     * School 애그리거트 내부 엔티티로, School이 삭제되면 함께 삭제된다.
     * orphanRemoval: 컬렉션에서 제거된 링크는 DB에서도 삭제된다.
     */
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SchoolLink> links = new ArrayList<>();

    @Builder
    private School(String name, String description, String nickname) {
        this.name = name;
        this.description = description;
        this.nickname = nickname;
    }

    public void addLink(SchoolLink link) {
        links.add(link);
        link.assignSchool(this);
    }

    public void removeLink(SchoolLink link) {
        links.remove(link);
    }
}
