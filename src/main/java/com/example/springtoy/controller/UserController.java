package com.example.springtoy.controller;

import com.example.springtoy.dto.ApiResponse;
import com.example.springtoy.dto.UserDTO;
import com.example.springtoy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 사용자 관련 API 요청을 처리하는 컨트롤러입니다.
 */
@RestController // JSON 형태로 결과를 반환하는 REST 컨트롤러임을 선언합니다.
@RequestMapping("/api/users") // 이 컨트롤러의 모든 API는 /api/users 경로로 시작합니다.
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 새로운 사용자를 생성합니다.
     * @param request 사용자 정보를 담은 DTO
     * @return 생성된 사용자 정보와 201 Created 상태 코드
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO.Response>> createUser(@RequestBody UserDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", userService.createUser(request)));
    }

    /**
     * 특정 ID의 사용자 정보를 조회합니다.
     * @param id 조회할 사용자의 ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO.Response>> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUser(id)));
    }

    /**
     * 모든 사용자 목록을 조회합니다.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO.Response>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success(userService.getAllUsers()));
    }

    /**
     * 특정 ID의 사용자 정보를 수정합니다.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO.Response>> updateUser(@PathVariable Long id, @RequestBody UserDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", userService.updateUser(id, request)));
    }

    /**
     * 특정 ID의 사용자를 삭제합니다.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}
