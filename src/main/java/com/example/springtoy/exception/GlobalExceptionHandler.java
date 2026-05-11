package com.example.springtoy.exception;

import com.example.springtoy.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 애플리케이션 전역에서 발생하는 예외를 한곳에서 처리하는 클래스입니다.
 */
@RestControllerAdvice // 모든 컨트롤러에서 발생하는 예외를 가로채서 처리합니다.
public class GlobalExceptionHandler {

    /**
     * RuntimeException 발생 시 처리하는 메서드입니다.
     * 주로 데이터를 찾지 못하거나 비즈니스 로직 에러 시 발생합니다.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Object>> handleRuntimeException(RuntimeException ex) {
        return new ResponseEntity<>(ApiResponse.error(ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    /**
     * 위에서 정의되지 않은 모든 일반적인 예외를 처리합니다.
     * 500 Internal Server Error를 반환합니다.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {
        return new ResponseEntity<>(ApiResponse.error("An unexpected error occurred: " + ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
