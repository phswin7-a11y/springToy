package com.example.springtoy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 모든 엔티티의 공통 속성인 생성/수정 시간을 관리하는 베이스 클래스입니다.
 * 이 클래스를 상속받는 엔티티들은 자동으로 createdAt, updatedAt 컬럼을 가집니다.
 */
@Getter
@MappedSuperclass // 테이블로 매핑되지 않고, 상속받는 자식 클래스에게 매핑 정보만 제공합니다.
@EntityListeners(AuditingEntityListener.class) // JPA Auditing 기능을 사용하여 시간을 자동 기록합니다.
public abstract class BaseTimeEntity {

    /**
     * 엔티티가 생성되어 저장될 때 시간이 자동 기록됩니다.
     * 한 번 기록된 후에는 수정되지 않도록 updatable = false를 설정합니다.
     */
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    /**
     * 엔티티의 값이 변경될 때마다 수정 시간이 자동 갱신됩니다.
     */
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
