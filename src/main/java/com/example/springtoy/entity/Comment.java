package com.example.springtoy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import java.time.LocalDateTime;

/**
 * 게시글에 달리는 댓글 정보를 저장하는 엔티티 클래스입니다.
 * 소프트 삭제(Soft Delete) 기능을 지원합니다.
 */
@Entity
@Table(name = "t_comment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE t_comment SET deleted = true WHERE id = ?")
@Where(clause = "deleted = false")
public class Comment extends BaseTimeEntity {
    /**
     * 댓글 고유 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 댓글 내용
     */
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    /**
     * 댓글이 달린 게시글 (게시글 엔티티와 다대일 연관관계)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_id")
    private Board board;

    /**
     * 댓글 작성자 (사용자 엔티티와 다대일 연관관계)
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
