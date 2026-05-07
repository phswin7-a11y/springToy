package com.example.springtoy.repository;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.dto.BoardSearchCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BoardRepositoryCustom {
    Page<BoardDTO.Response> search(BoardSearchCondition condition, Pageable pageable);
}
