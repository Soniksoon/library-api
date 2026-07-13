package com.library.search.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.search.model.dto.BookRequest;
import com.library.search.model.dto.BookResponse;
import com.library.search.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookService bookService;

    @Test
    void shouldCreateBook() throws Exception {

        BookRequest request = new BookRequest();

        request.setTitle("Clean Code");
        request.setPublicationYear(2008);
        request.setGenre("Programming");
        request.setIsbn("1234567890");
        request.setAuthorId(1L);

        BookResponse response =
                BookResponse.builder()
                        .id(1L)
                        .title("Clean Code")
                        .genre("Programming")
                        .build();

        when(bookService.createBook(any(BookRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        objectMapper.writeValueAsString(request)
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title")
                        .value("Clean Code"));

        verify(bookService)
                .createBook(any(BookRequest.class));

    }

    @Test
    void shouldGetBookById() throws Exception {

        BookResponse response =
                BookResponse.builder()
                        .id(1L)
                        .title("Java")
                        .build();

        when(bookService.getBookById(1L))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/books/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id")
                        .value(1))
                .andExpect(jsonPath("$.title")
                        .value("Java"));



    }

    @Test
    void shouldDeleteBook() throws Exception {

        doNothing()
                .when(bookService)
                .deleteBook(1L);

        mockMvc.perform(
                        delete("/api/books/1")
                )
                .andExpect(status().isNoContent());

        verify(bookService)
                .deleteBook(1L);

    }

}