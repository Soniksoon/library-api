package com.library.search.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookResponse {

    private Long id;

    private String title;

    private Integer publicationYear;

    private String genre;

    private String isbn;

    private Long authorId;

    private String authorName;
}
