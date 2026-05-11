package com.example.springtoy.service.impl;

import com.example.springtoy.dto.UserDTO;
import com.example.springtoy.entity.User;
import com.example.springtoy.mapper.UserMapper;
import com.example.springtoy.repository.UserRepository;
import com.example.springtoy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 사용자 관련 비즈니스 로직을 처리하는 서비스 구현 클래스입니다.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) // 기본적으로 읽기 전용 트랜잭션을 설정하여 성능을 최적화합니다.
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    /**
     * 새로운 사용자를 등록합니다.
     * 비밀번호는 안전하게 암호화하여 저장합니다.
     */
    @Override
    @Transactional // 데이터 변경이 일어나므로 쓰기 트랜잭션을 설정합니다.
    public UserDTO.Response createUser(UserDTO.Request request) {
        User user = userMapper.toEntity(request);
        // 비밀번호 암호화 후 설정
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    /**
     * 특정 ID의 사용자 정보를 조회합니다.
     */
    @Override
    public UserDTO.Response getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toResponse(user);
    }

    /**
     * 전체 사용자 목록을 조회합니다.
     */
    @Override
    public List<UserDTO.Response> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * 사용자 정보를 수정합니다.
     * 더티 체킹(Dirty Checking)을 활용하여 변경 사항을 DB에 반영합니다.
     */
    @Override
    @Transactional
    public UserDTO.Response updateUser(Long id, UserDTO.Request request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setUsername(request.getUsername());
        // 비밀번호가 입력된 경우에만 수정
        if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        user.setEmail(request.getEmail());
        
        return userMapper.toResponse(user);
    }

    /**
     * 사용자를 삭제합니다.
     */
    @Override
    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
