package com.example.springtoy.service;

import com.example.springtoy.dto.CommentDTO;
import java.util.List;

public interface CommentService {
    CommentDTO.Response createComment(CommentDTO.Request request);
    CommentDTO.Response getComment(Long id);
    List<CommentDTO.Response> getCommentsByBoard(Long boardId);
    CommentDTO.Response updateComment(Long id, CommentDTO.Request request);
    void deleteComment(Long id);
}
