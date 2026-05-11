package com.example.springtoy.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 모든 API 응답의 공통 형식을 정의하는 클래스입니다.
 * 성공 여부, 메시지, 실제 데이터, 응답 시간을 포함합니다.
 *
 * @param <T> 응답 데이터의 타입
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success; // API 호출 성공 여부
    private String message;  // 응답 메시지 (성공/에러 메시지)
    private T data;          // 실제 응답 데이터
    private LocalDateTime timestamp; // 응답 생성 시각

    /**
     * 성공 응답을 생성하는 정적 팩토리 메서드 (메시지 기본값: "Success")
     */
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("Success")
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 사용자 정의 메시지를 포함한 성공 응답을 생성합니다.
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * 에러 발생 시 사용할 응답을 생성합니다.
     */
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
