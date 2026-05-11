package com.example.springtoy.mapper;

import com.example.springtoy.dto.UserDTO;
import com.example.springtoy.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T16:07:14+0900",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserDTO.Request request) {
        if ( request == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.email( request.getEmail() );
        user.password( request.getPassword() );
        user.username( request.getUsername() );

        return user.build();
    }

    @Override
    public UserDTO.Response toResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO.Response.ResponseBuilder response = UserDTO.Response.builder();

        response.email( user.getEmail() );
        response.id( user.getId() );
        response.username( user.getUsername() );

        return response.build();
    }
}
