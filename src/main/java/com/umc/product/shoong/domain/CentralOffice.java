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
 * 중앙운영사무국(CentralOffice) - 애그리거트 루트
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>기수(Generation)의 생명주기를 따른다. 기수가 시작되면 생성되고, 기수가 끝나면 폐기.</li>
 *   <li>generationId로 소속 기수를 참조한다. Generation과 별도 애그리거트이므로
 *       {@code @ManyToOne} 대신 ID 참조를 사용한다.</li>
 *   <li>기수당 하나의 중앙운영사무국이 존재한다.</li>
 * </ul>
 *
 * <h3>애그리거트 간 참조</h3>
 * <pre>
 * CentralOffice --generationId--&gt; Generation (ID 참조)
 * </pre>
 */
@Entity
@Table(name = "shoong_central_office")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CentralOffice extends BaseEntity {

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
    private CentralOffice(Long generationId, String name) {
        this.generationId = generationId;
        this.name = name;
    }
}
