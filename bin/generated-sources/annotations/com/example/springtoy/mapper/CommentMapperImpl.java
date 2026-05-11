package com.example.springtoy.mapper;

import com.example.springtoy.dto.CommentDTO;
import com.example.springtoy.entity.Comment;
import com.example.springtoy.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T16:07:14+0900",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class CommentMapperImpl implements CommentMapper {

    @Override
    public Comment toEntity(CommentDTO.Request request) {
        if ( request == null ) {
            return null;
        }

        Comment.CommentBuilder comment = Comment.builder();

        comment.content( request.getContent() );

        return comment.build();
    }

    @Override
    public CommentDTO.Response toResponse(Comment comment) {
        if ( comment == null ) {
            return null;
        }

        CommentDTO.Response.ResponseBuilder response = CommentDTO.Response.builder();

        response.writerName( commentWriterUsername( comment ) );
        response.content( comment.getContent() );
        response.createdAt( comment.getCreatedAt() );
        response.id( comment.getId() );

        return response.build();
    }

    private String commentWriterUsername(Comment comment) {
        if ( comment == null ) {
            return null;
        }
        User writer = comment.getWriter();
        if ( writer == null ) {
            return null;
        }
        String username = writer.getUsername();
        if ( username == null ) {
            return null;
        }
        return username;
    }
}
