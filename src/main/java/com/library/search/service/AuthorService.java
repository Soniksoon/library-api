package com.library.search.service;


import com.library.search.model.dto.AuthorRequest;
import com.library.search.model.dto.AuthorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuthorService {

    AuthorResponse createAuthor(AuthorRequest request);

    AuthorResponse getAuthorById(Long id);

    Page<AuthorResponse> getAllAuthors(Pageable pageable);

    AuthorResponse updateAuthor(Long id, AuthorRequest request);

    void deleteAuthor(Long id);

}
