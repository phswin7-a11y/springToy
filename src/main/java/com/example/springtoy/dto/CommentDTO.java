package com.example.springtoy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

/**
 * 댓글 관련 데이터 전송 객체(DTO)를 정의한 클래스입니다.
 */
public class CommentDTO {
    
    /**
     * 댓글 작성 시 사용되는 요청 DTO입니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        @NotBlank(message = "Content is required")
        private String content;
        
        @NotNull(message = "Board ID is required")
        private Long boardId;
        
        @NotNull(message = "User ID is required")
        private Long userId;
    }

    /**
     * 댓글 조회 시 사용되는 응답 DTO입니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String content;
        private String writerName;
        private LocalDateTime createdAt;
    }
}
