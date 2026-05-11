package com.example.springtoy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

/**
 * 게시글 관련 데이터 전송 객체(DTO)를 정의한 클래스입니다.
 */
public class BoardDTO {
    
    /**
     * 게시글 생성 및 수정 시 사용되는 요청 DTO입니다.
     * Bean Validation 어노테이션을 사용하여 입력값을 검증합니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        @NotBlank(message = "Title is required") // 제목은 공백일 수 없습니다.
        private String title;
        
        @NotBlank(message = "Content is required") // 내용은 공백일 수 없습니다.
        private String content;
        
        @NotNull(message = "User ID is required") // 작성자 ID는 필수입니다.
        private Long userId;
    }

    /**
     * 게시글 상세 정보나 목록 조회 시 사용되는 응답 DTO입니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String title;
        private String content;
        private String writerName; // 작성자의 이름(username)을 담습니다.
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
