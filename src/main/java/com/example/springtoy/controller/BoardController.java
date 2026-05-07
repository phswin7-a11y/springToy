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

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<ApiResponse<BoardDTO.Response>> createBoard(@Valid @RequestBody BoardDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Board created successfully", boardService.createBoard(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BoardDTO.Response>> getBoard(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(boardService.getBoard(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<BoardDTO.Response>>> getAllBoards(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(boardService.getAllBoards(pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BoardDTO.Response>> updateBoard(@PathVariable Long id, @Valid @RequestBody BoardDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.success("Board updated successfully", boardService.updateBoard(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
        return ResponseEntity.ok(ApiResponse.success("Board deleted successfully", null));
    }
}
