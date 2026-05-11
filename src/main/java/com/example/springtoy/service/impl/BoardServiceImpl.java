package com.example.springtoy.service.impl;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.dto.BoardSearchCondition;
import com.example.springtoy.entity.Board;
import com.example.springtoy.entity.User;
import com.example.springtoy.mapper.BoardMapper;
import com.example.springtoy.repository.BoardRepository;
import com.example.springtoy.repository.UserRepository;
import com.example.springtoy.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 게시판 관련 비즈니스 로직을 처리하는 서비스 구현 클래스입니다.
 * 스프링 캐시를 사용하여 조회 성능을 높였습니다.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private final BoardMapper boardMapper;

    /**
     * 게시글을 작성합니다.
     * 게시글이 추가되면 기존의 게시글 목록 캐시를 비웁니다.
     */
    @Override
    @Transactional
    @CacheEvict(value = "boards", allEntries = true)
    public BoardDTO.Response createBoard(BoardDTO.Request request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Board board = boardMapper.toEntity(request);
        board.setWriter(user);
        Board savedBoard = boardRepository.save(board);
        return boardMapper.toResponse(savedBoard);
    }

    /**
     * 특정 게시글을 조회합니다. 결과를 캐싱하여 반복 조회 시 성능을 개선합니다.
     */
    @Override
    @Cacheable(value = "board", key = "#id")
    public BoardDTO.Response getBoard(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        return boardMapper.toResponse(board);
    }

    /**
     * 페이징 처리된 게시글 목록을 조회합니다.
     */
    @Override
    @Cacheable(value = "boards", key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    public Page<BoardDTO.Response> getAllBoards(Pageable pageable) {
        return boardRepository.findAll(pageable)
                .map(boardMapper::toResponse);
    }

    /**
     * 조건에 맞는 게시글을 검색합니다. (Querydsl 등을 활용한 복합 검색)
     */
    @Override
    public Page<BoardDTO.Response> searchBoards(BoardSearchCondition condition, Pageable pageable) {
        return boardRepository.search(condition, pageable);
    }

    /**
     * 게시글을 수정합니다. 수정 후 관련 캐시를 삭제하여 데이터 일관성을 유지합니다.
     */
    @Override
    @Transactional
    @CacheEvict(value = {"board", "boards"}, allEntries = true)
    public BoardDTO.Response updateBoard(Long id, BoardDTO.Request request) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        return boardMapper.toResponse(board);
    }

    /**
     * 게시글을 삭제합니다. (소프트 삭제 적용)
     */
    @Override
    @Transactional
    @CacheEvict(value = {"board", "boards"}, allEntries = true)
    public void deleteBoard(Long id) {
        boardRepository.deleteById(id);
    }
}
