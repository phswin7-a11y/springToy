package com.example.springtoy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import java.time.LocalDateTime;

/**
 * 게시판 게시글 정보를 저장하는 엔티티 클래스입니다.
 * 소프트 삭제(Soft Delete) 기능을 지원합니다.
 */
@Entity
@Table(name = "t_board")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// 삭제 요청 시 실제로 DB에서 삭제하는 대신 deleted 컬럼을 true로 업데이트합니다.
@SQLDelete(sql = "UPDATE t_board SET deleted = true WHERE id = ?")
// 조회 시 deleted가 false인 데이터만 가져오도록 기본 조건을 설정합니다.
@Where(clause = "deleted = false")
public class Board extends BaseTimeEntity {
    /**
     * 게시글 고유 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 게시글 제목
     */
    @Column(nullable = false)
    private String title;

    /**
     * 게시글 내용 (긴 텍스트를 저장하기 위해 TEXT 타입으로 지정)
     */
    @Column(columnDefinition = "TEXT")
    private String content;

    /**
     * 게시글 작성자 (사용자 엔티티와 다대일 연관관계)
     * LAZY 로딩을 사용하여 실제로 사용될 때 데이터를 불러오도록 성능을 최적화합니다.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User writer;

    /**
     * 삭제 여부 상태 플래그 (소프트 삭제용)
     */
    @Builder.Default
    private boolean deleted = false;
}
