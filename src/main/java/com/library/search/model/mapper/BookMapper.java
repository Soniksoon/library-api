package com.library.search.model.mapper;

import com.library.search.model.dto.BookRequest;
import com.library.search.model.dto.BookResponse;
import com.library.search.model.entity.AuthorEntity;
import com.library.search.model.entity.BookEntity;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookEntity toEntity(BookRequest request, AuthorEntity author) {

        if (request == null) {
            return null;
        }

        return BookEntity.builder()
                .title(request.getTitle())
                .publicationYear(request.getPublicationYear())
                .genre(request.getGenre())
                .isbn(request.getIsbn())
                .author(author)
                .build();
    }

    public BookResponse toResponse(BookEntity entity) {

        if (entity == null) {
            return null;
        }

        return BookResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .publicationYear(entity.getPublicationYear())
                .genre(entity.getGenre())
                .isbn(entity.getIsbn())
                .authorId(entity.getAuthor().getId())
                .authorName(entity.getAuthor().getFullName())
                .build();
    }

    public void updateEntity(BookRequest request,
                             BookEntity entity,
                             AuthorEntity author) {

        entity.setTitle(request.getTitle());
        entity.setPublicationYear(request.getPublicationYear());
        entity.setGenre(request.getGenre());
        entity.setIsbn(request.getIsbn());
        entity.setAuthor(author);
    }
}
