package com.library.search.service;

import com.library.search.exception.AuthorNotFoundException;
import com.library.search.exception.BookNotFoundException;
import com.library.search.exception.DuplicateBookException;
import com.library.search.model.dto.BookRequest;
import com.library.search.model.dto.BookResponse;
import com.library.search.model.entity.AuthorEntity;
import com.library.search.model.entity.BookEntity;
import com.library.search.model.mapper.BookMapper;
import com.library.search.repository.AuthorRepository;
import com.library.search.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper mapper;

    @Override
    public BookResponse createBook(BookRequest request) {

        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new DuplicateBookException(request.getIsbn());
        }

        AuthorEntity author = findAuthor(request.getAuthorId());

        BookEntity entity = mapper.toEntity(request, author);

        return mapper.toResponse(bookRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {

        return mapper.toResponse(findBook(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getAllBooks(Pageable pageable) {

        return bookRepository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {

        BookEntity entity = findBook(id);

        AuthorEntity author = findAuthor(request.getAuthorId());

        mapper.updateEntity(request, entity, author);

        return mapper.toResponse(bookRepository.save(entity));
    }

    @Override
    public void deleteBook(Long id) {

        BookEntity entity = findBook(id);

        bookRepository.delete(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> searchByTitle(String title, Pageable pageable) {

        return bookRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(mapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> findByGenre(String genre, Pageable pageable) {

        return bookRepository.findByGenreIgnoreCase(genre, pageable)
                .map(mapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> findByAuthor(Long authorId, Pageable pageable) {

        return bookRepository.findByAuthorId(authorId, pageable)
                .map(mapper::toResponse);
    }

    private BookEntity findBook(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    private AuthorEntity findAuthor(Long id) {

        return authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException(id));
    }

}
