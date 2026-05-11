package com.example.springtoy.controller;

import com.example.springtoy.dto.ApiResponse;
import com.example.springtoy.dto.CommentDTO;
import com.example.springtoy.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 댓글 관련 API 요청을 처리하는 컨트롤러입니다.
 */
@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    /**
     * 댓글을 생성합니다.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<CommentDTO.Response>> createComment(@Valid @RequestBody CommentDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Comment created successfully", commentService.createComment(request)));
    }

    /**
     * 특정 ID의 댓글을 조회합니다.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentDTO.Response>> getComment(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(commentService.getComment(id)));
    }

    /**
     * 특정 게시글에 달린 모든 댓글을 조회합니다.
     * @param boardId 게시글 ID
     */
    @GetMapping("/board/{boardId}")
    public ResponseEntity<ApiResponse<List<CommentDTO.Response>>> getCommentsByBoard(@PathVariable Long boardId) {
        return ResponseEntity.ok(ApiResponse.success(commentService.getCommentsByBoard(boardId)));
    }

    /**
     * 댓글 내용을 수정합니다.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentDTO.Response>> updateComment(@PathVariable Long id, @Valid @RequestBody CommentDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("Comment updated successfully", commentService.updateComment(id, request)));
    }

    /**
     * 댓글을 삭제합니다.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok(ApiResponse.success("Comment deleted successfully", null));
    }
}
