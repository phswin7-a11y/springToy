package com.example.springtoy.service.impl;

import com.example.springtoy.dto.CommentDTO;
import com.example.springtoy.entity.Board;
import com.example.springtoy.entity.Comment;
import com.example.springtoy.entity.User;
import com.example.springtoy.mapper.CommentMapper;
import com.example.springtoy.repository.BoardRepository;
import com.example.springtoy.repository.CommentRepository;
import com.example.springtoy.repository.UserRepository;
import com.example.springtoy.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 댓글 관련 비즈니스 로직을 처리하는 서비스 구현 클래스입니다.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    /**
     * 특정 게시글에 댓글을 작성합니다.
     */
    @Override
    @Transactional
    public CommentDTO.Response createComment(CommentDTO.Request request) {
        // 댓글을 달 게시글이 존재하는지 확인
        Board board = boardRepository.findById(request.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));
        // 작성자(사용자)가 존재하는지 확인
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = commentMapper.toEntity(request);
        comment.setBoard(board);
        comment.setWriter(user);
        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toResponse(savedComment);
    }

    /**
     * 특정 댓글 상세 정보를 조회합니다.
     */
    @Override
    public CommentDTO.Response getComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        return commentMapper.toResponse(comment);
    }

    /**
     * 특정 게시글의 모든 댓글 목록을 조회합니다.
     */
    @Override
    public List<CommentDTO.Response> getCommentsByBoard(Long boardId) {
        return commentRepository.findByBoardId(boardId).stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * 댓글 내용을 수정합니다.
     */
    @Override
    @Transactional
    public CommentDTO.Response updateComment(Long id, CommentDTO.Request request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        comment.setContent(request.getContent());
        return commentMapper.toResponse(comment);
    }

    /**
     * 댓글을 삭제합니다.
     */
    @Override
    @Transactional
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
