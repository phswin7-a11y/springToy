package com.example.springtoy.mapper;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.entity.Board;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BoardMapper {
    @Mapping(target = "writer", ignore = true)
    Board toEntity(BoardDTO.Request request);

    @Mapping(source = "writer.username", target = "writerName")
    BoardDTO.Response toResponse(Board board);
}
