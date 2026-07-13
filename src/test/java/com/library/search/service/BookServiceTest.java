package com.library.search.service;

import com.library.search.exception.BookNotFoundException;
import com.library.search.model.dto.BookResponse;
import com.library.search.model.entity.BookEntity;
import com.library.search.model.mapper.BookMapper;
import com.library.search.repository.AuthorRepository;
import com.library.search.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void shouldReturnBookById() {

        BookEntity book = BookEntity.builder()
                .id(1L)
                .title("Java")
                .build();

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        BookResponse response =
                BookResponse.builder()
                        .id(1L)
                        .title("Java")
                        .build();

        when(bookMapper.toResponse(book))
                .thenReturn(response);

        BookResponse result =
                bookService.getBookById(1L);

        assertEquals(
                "Java",
                result.getTitle()
        );

        verify(bookRepository)
                .findById(1L);

    }

    @Test
    void shouldThrowExceptionWhenBookNotFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookById(1L)
        );

    }

}
