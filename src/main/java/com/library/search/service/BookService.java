package com.library.search.service;

import com.library.search.model.dto.BookRequest;
import com.library.search.model.dto.BookResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {

    BookResponse createBook(BookRequest request);

    BookResponse getBookById(Long id);

    Page<BookResponse> getAllBooks(Pageable pageable);

    BookResponse updateBook(Long id, BookRequest request);

    void deleteBook(Long id);

    Page<BookResponse> searchByTitle(String title, Pageable pageable);

    Page<BookResponse> findByGenre(String genre, Pageable pageable);

    Page<BookResponse> findByAuthor(Long authorId, Pageable pageable);

}
