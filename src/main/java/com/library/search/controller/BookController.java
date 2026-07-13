package com.library.search.controller;

import com.library.search.model.dto.BookRequest;
import com.library.search.model.dto.BookResponse;
import com.library.search.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookService.createBook(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBook(@PathVariable Long id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping
    public ResponseEntity<Page<BookResponse>> getBooks(Pageable pageable) {

        return ResponseEntity.ok(bookService.getAllBooks(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<BookResponse>> searchByTitle(
            @RequestParam String title,
            Pageable pageable) {

        return ResponseEntity.ok(bookService.searchByTitle(title, pageable));
    }

    @GetMapping("/genre")
    public ResponseEntity<Page<BookResponse>> findByGenre(
            @RequestParam String genre,
            Pageable pageable) {

        return ResponseEntity.ok(bookService.findByGenre(genre, pageable));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<Page<BookResponse>> findByAuthor(
            @PathVariable Long authorId,
            Pageable pageable) {

        return ResponseEntity.ok(bookService.findByAuthor(authorId, pageable));
    }

}
