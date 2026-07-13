package com.library.search.repository;

import com.library.search.model.entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

    Page<BookEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<BookEntity> findByGenreIgnoreCase(String genre, Pageable pageable);

    Page<BookEntity> findByAuthorId(Long authorId, Pageable pageable);

    boolean existsByIsbn(String isbn);
}
