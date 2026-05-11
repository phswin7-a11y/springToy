package com.example.springtoy.mapper;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.entity.Board;
import com.example.springtoy.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T16:07:14+0900",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class BoardMapperImpl implements BoardMapper {

    @Override
    public Board toEntity(BoardDTO.Request request) {
        if ( request == null ) {
            return null;
        }

        Board.BoardBuilder board = Board.builder();

        board.content( request.getContent() );
        board.title( request.getTitle() );

        return board.build();
    }

    @Override
    public BoardDTO.Response toResponse(Board board) {
        if ( board == null ) {
            return null;
        }

        BoardDTO.Response.ResponseBuilder response = BoardDTO.Response.builder();

        response.writerName( boardWriterUsername( board ) );
        response.content( board.getContent() );
        response.createdAt( board.getCreatedAt() );
        response.id( board.getId() );
        response.title( board.getTitle() );
        response.updatedAt( board.getUpdatedAt() );

        return response.build();
    }

    private String boardWriterUsername(Board board) {
        if ( board == null ) {
            return null;
        }
        User writer = board.getWriter();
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
