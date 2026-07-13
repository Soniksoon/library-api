package com.library.search.service;

import com.library.search.exception.AuthorNotFoundException;
import com.library.search.model.dto.AuthorResponse;
import com.library.search.model.entity.AuthorEntity;
import com.library.search.model.mapper.AuthorMapper;
import com.library.search.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private AuthorMapper authorMapper;

    @InjectMocks
    private AuthorServiceImpl authorService;

    @Test
    void shouldReturnAuthorById(){

        AuthorEntity author =
                AuthorEntity.builder()
                        .id(1L)
                        .fullName("Leo Tolstoy")
                        .build();

        when(authorRepository.findById(1L))
                .thenReturn(Optional.of(author));

        when(authorMapper.toResponse(author))
                .thenReturn(
                        AuthorResponse.builder()
                                .id(1L)
                                .fullName("Leo Tolstoy")
                                .build()
                );

        AuthorResponse response =
                authorService.getAuthorById(1L);

        assertEquals(
                "Leo Tolstoy",
                response.getFullName()
        );

    }

    @Test
    void shouldThrowExceptionWhenAuthorNotFound(){

        when(authorRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                AuthorNotFoundException.class,
                () -> authorService.getAuthorById(1L)
        );

    }

}
