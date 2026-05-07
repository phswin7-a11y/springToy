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

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private final BoardMapper boardMapper;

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

    @Override
    @Cacheable(value = "board", key = "#id")
    public BoardDTO.Response getBoard(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found"));
        return boardMapper.toResponse(board);
    }

    @Override
    @Cacheable(value = "boards", key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    public Page<BoardDTO.Response> getAllBoards(Pageable pageable) {
        return boardRepository.findAll(pageable)
                .map(boardMapper::toResponse);
    }

    @Override
    public Page<BoardDTO.Response> searchBoards(BoardSearchCondition condition, Pageable pageable) {
        return boardRepository.search(condition, pageable);
    }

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

    @Override
    @Transactional
    @CacheEvict(value = {"board", "boards"}, allEntries = true)
    public void deleteBoard(Long id) {
        boardRepository.deleteById(id);
    }
}
