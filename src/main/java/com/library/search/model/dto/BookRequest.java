package com.library.search.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookRequest {

    @NotBlank(message = "Book title is required")
    @Size(max = 255)
    private String title;

    @NotNull
    @Min(1450)
    @Max(2100)
    private Integer publicationYear;

    @NotBlank
    @Size(max = 50)
    private String genre;

    @NotBlank
    @Size(min = 10, max = 17)
    private String isbn;

    @NotNull
    private Long authorId;
}
