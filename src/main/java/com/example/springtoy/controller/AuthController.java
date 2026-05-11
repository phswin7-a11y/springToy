package com.example.springtoy.controller;

import com.example.springtoy.dto.ApiResponse;
import com.example.springtoy.dto.AuthDTO;
import com.example.springtoy.dto.UserDTO;
import com.example.springtoy.security.JwtTokenProvider;
import com.example.springtoy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 인증 및 인가 관련 API 요청을 처리하는 컨트롤러입니다. (회원가입, 로그인 등)
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtTokenProvider tokenProvider;

    /**
     * 회원 가입을 처리합니다.
     */
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserDTO.Response>> signup(@RequestBody UserDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("User registered successfully", userService.createUser(request)));
    }

    /**
     * 로그인을 처리하고 JWT 토큰을 발급합니다.
     * @param request 로그인 정보(ID, 비밀번호)
     * @return 발급된 JWT 토큰 정보
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthDTO.TokenResponse>> login(@RequestBody AuthDTO.LoginRequest request) {
        // 아이디와 비밀번호로 인증을 시도합니다.
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 인증 성공 시 사용자 정보를 가져와 토큰을 생성합니다.
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = tokenProvider.generateToken(userDetails);

        return ResponseEntity.ok(ApiResponse.success("Login successful", 
                AuthDTO.TokenResponse.builder()
                        .accessToken(token)
                        .tokenType("Bearer")
                        .build()));
    }
}
