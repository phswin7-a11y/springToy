package com.example.springtoy.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * 사용자 정보를 저장하는 엔티티 클래스입니다.
 * BaseTimeEntity를 상속받아 생성 및 수정 시간을 자동으로 관리합니다.
 */
@Entity
@Table(name = "t_user") // 데이터베이스 테이블 이름을 t_user로 지정합니다.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseTimeEntity {
    /**
     * 사용자의 고유 식별자 (Primary Key)
     * IDENTITY 전략을 사용하여 DB에서 자동으로 ID를 생성합니다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 사용자 로그인 ID
     * null일 수 없으며 고유한 값이어야 합니다.
     */
    @Column(nullable = false, unique = true)
    private String username;

    /**
     * 사용자 비밀번호 (암호화되어 저장됩니다)
     */
    @Column(nullable = false)
    private String password;

    /**
     * 사용자 이메일 주소
     */
    private String email;
}
