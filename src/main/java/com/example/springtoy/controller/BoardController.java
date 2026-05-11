package com.example.springtoy.controller;

import com.example.springtoy.dto.ApiResponse;
import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.dto.BoardSearchCondition;
import com.example.springtoy.service.BoardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 게시판 관련 API 요청을 처리하는 컨트롤러입니다.
 */
@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    /**
     * 게시글을 작성합니다.
     * @param request 게시글 정보를 담은 DTO (@Valid를 통해 데이터 유효성을 검증합니다)
     */
    @PostMapping
    public ResponseEntity<ApiResponse<BoardDTO.Response>> createBoard(@Valid @RequestBody BoardDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Board created successfully", boardService.createBoard(request)));
    }

    /**
     * 특정 게시글을 조회합니다.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BoardDTO.Response>> getBoard(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(boardService.getBoard(id)));
    }

    /**
     * 전체 게시글 목록을 페이징하여 조회합니다.
     * @param pageable 페이징 정보 (기본값: 10개씩, 작성일 기준 내림차순 정렬)
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<BoardDTO.Response>>> getAllBoards(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(boardService.getAllBoards(pageable)));
    }

    /**
     * 게시글을 수정합니다.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BoardDTO.Response>> updateBoard(@PathVariable Long id, @Valid @RequestBody BoardDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("Board updated successfully", boardService.updateBoard(id, request)));
    }

    /**
     * 게시글을 삭제합니다.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
        return ResponseEntity.ok(ApiResponse.success("Board deleted successfully", null));
    }
}
