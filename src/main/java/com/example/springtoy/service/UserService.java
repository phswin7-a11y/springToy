package com.example.springtoy.service;

import com.example.springtoy.dto.UserDTO;
import java.util.List;

public interface UserService {
    UserDTO.Response createUser(UserDTO.Request request);
    UserDTO.Response getUser(Long id);
    List<UserDTO.Response> getAllUsers();
    UserDTO.Response updateUser(Long id, UserDTO.Request request);
    void deleteUser(Long id);
}
