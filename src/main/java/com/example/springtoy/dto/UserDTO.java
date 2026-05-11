package com.example.springtoy.dto;

import lombok.*;

/**
 * 사용자 관련 데이터 전송 객체(DTO)를 정의한 클래스입니다.
 * 내부 클래스를 사용하여 요청(Request)과 응답(Response)용 DTO를 관리합니다.
 */
public class UserDTO {
    
    /**
     * 회원 가입이나 정보 수정 시 클라이언트로부터 받는 요청 데이터입니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private String username;
        private String password;
        private String email;
    }

    /**
     * 사용자 정보를 조회할 때 클라이언트에게 돌려주는 응답 데이터입니다.
     * 비밀번호와 같은 민감한 정보는 포함하지 않습니다.
     */
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String username;
        private String email;
    }
}
