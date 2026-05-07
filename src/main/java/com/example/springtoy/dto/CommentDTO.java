package com.example.springtoy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

public class CommentDTO {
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
