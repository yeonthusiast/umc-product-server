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
 * 총괄단(Directorate) - 애그리거트 루트
 *
 * <h3>설계 결정</h3>
 * <ul>
 *   <li>기수(Generation)와 무관하게 영속하는 고정 조직이다.</li>
 *   <li>organization 도메인 내에서 School과 함께 기수 생명주기에 종속되지 않는 엔티티.</li>
 *   <li>총괄단은 여러 기수에 걸쳐 존재하므로 generationId를 갖지 않는다.</li>
 * </ul>
 */
@Entity
@Table(name = "shoong_directorate")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Directorate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Builder
    private Directorate(String name) {
        this.name = name;
    }
}
