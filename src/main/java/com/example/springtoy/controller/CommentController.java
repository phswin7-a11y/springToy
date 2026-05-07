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

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<ApiResponse<CommentDTO.Response>> createComment(@Valid @RequestBody CommentDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Comment created successfully", commentService.createComment(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentDTO.Response>> getComment(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(commentService.getComment(id)));
    }

    @GetMapping("/board/{boardId}")
    public ResponseEntity<ApiResponse<List<CommentDTO.Response>>> getCommentsByBoard(@PathVariable Long boardId) {
        return ResponseEntity.ok(ApiResponse.success(commentService.getCommentsByBoard(boardId)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentDTO.Response>> updateComment(@PathVariable Long id, @Valid @RequestBody CommentDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("Comment updated successfully", commentService.updateComment(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok(ApiResponse.success("Comment deleted successfully", null));
    }
}
