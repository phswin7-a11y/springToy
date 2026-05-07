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

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final BoardRepository boardRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    @Transactional
    public CommentDTO.Response createComment(CommentDTO.Request request) {
        Board board = boardRepository.findById(request.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = commentMapper.toEntity(request);
        comment.setBoard(board);
        comment.setWriter(user);
        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toResponse(savedComment);
    }

    @Override
    public CommentDTO.Response getComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        return commentMapper.toResponse(comment);
    }

    @Override
    public List<CommentDTO.Response> getCommentsByBoard(Long boardId) {
        return commentRepository.findByBoardId(boardId).stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CommentDTO.Response updateComment(Long id, CommentDTO.Request request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        comment.setContent(request.getContent());
        return commentMapper.toResponse(comment);
    }

    @Override
    @Transactional
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
