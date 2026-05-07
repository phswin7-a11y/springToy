package com.example.springtoy.mapper;

import com.example.springtoy.dto.CommentDTO;
import com.example.springtoy.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommentMapper {
    @Mapping(target = "board", ignore = true)
    @Mapping(target = "writer", ignore = true)
    Comment toEntity(CommentDTO.Request request);

    @Mapping(source = "writer.username", target = "writerName")
    CommentDTO.Response toResponse(Comment comment);
}
