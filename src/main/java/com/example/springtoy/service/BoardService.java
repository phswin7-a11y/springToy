package com.example.springtoy.service;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.dto.BoardSearchCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface BoardService {
    BoardDTO.Response createBoard(BoardDTO.Request request);
    BoardDTO.Response getBoard(Long id);
    Page<BoardDTO.Response> getAllBoards(Pageable pageable);
    Page<BoardDTO.Response> searchBoards(BoardSearchCondition condition, Pageable pageable);
    BoardDTO.Response updateBoard(Long id, BoardDTO.Request request);
    void deleteBoard(Long id);
}
