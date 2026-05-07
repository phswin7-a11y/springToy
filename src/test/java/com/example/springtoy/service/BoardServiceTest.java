package com.example.springtoy.service;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.entity.Board;
import com.example.springtoy.entity.User;
import com.example.springtoy.repository.BoardRepository;
import com.example.springtoy.repository.UserRepository;
import com.example.springtoy.service.impl.BoardServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BoardServiceImpl boardService;

    private User user;
    private Board board;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .username("testuser")
                .build();

        board = Board.builder()
                .id(1L)
                .title("Test Title")
                .content("Test Content")
                .writer(user)
                .build();
    }

    @Test
    void createBoard_Success() {
        // given
        BoardDTO.Request request = BoardDTO.Request.builder()
                .title("Test Title")
                .content("Test Content")
                .userId(1L)
                .build();

        given(userRepository.findById(1L)).willReturn(Optional.of(user));
        given(boardRepository.save(any(Board.class))).willReturn(board);

        // when
        BoardDTO.Response response = boardService.createBoard(request);

        // then
        assertThat(response.getTitle()).isEqualTo(request.getTitle());
        assertThat(response.getWriterName()).isEqualTo(user.getUsername());
        verify(boardRepository).save(any(Board.class));
    }

    @Test
    void getBoard_Success() {
        // given
        given(boardRepository.findById(1L)).willReturn(Optional.of(board));

        // when
        BoardDTO.Response response = boardService.getBoard(1L);

        // then
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getTitle()).isEqualTo("Test Title");
    }
}
