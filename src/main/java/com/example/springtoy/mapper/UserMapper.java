package com.example.springtoy.mapper;

import com.example.springtoy.dto.UserDTO;
import com.example.springtoy.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    User toEntity(UserDTO.Request request);
    UserDTO.Response toResponse(User user);
}
