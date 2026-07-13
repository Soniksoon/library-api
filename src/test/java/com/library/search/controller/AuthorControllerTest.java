package com.library.search.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.search.model.dto.AuthorRequest;
import com.library.search.model.dto.AuthorResponse;
import com.library.search.service.AuthorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthorController.class)
class AuthorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthorService authorService;

    @Test
    void shouldCreateAuthor() throws Exception {

        AuthorRequest request = new AuthorRequest();

        request.setFullName("Leo Tolstoy");
        request.setBirthYear(1828);

        AuthorResponse response =
                AuthorResponse.builder()
                        .id(1L)
                        .fullName("Leo Tolstoy")
                        .birthYear(1828)
                        .build();

        when(authorService.createAuthor(any()))
                .thenReturn(response);

        mockMvc.perform(
                        post("/api/authors")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        objectMapper.writeValueAsString(request)
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fullName")
                        .value("Leo Tolstoy"));

    }

    @Test
    void shouldGetAuthorById() throws Exception {

        AuthorResponse response =
                AuthorResponse.builder()
                        .id(1L)
                        .fullName("Leo Tolstoy")
                        .build();

        when(authorService.getAuthorById(1L))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/authors/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id")
                        .value(1));

    }

}
