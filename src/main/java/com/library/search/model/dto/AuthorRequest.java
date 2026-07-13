package com.library.search.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AuthorRequest {

    @NotBlank(message = "Author name is required")
    @Size(max = 100)
    private String fullName;

    @Min(value = 1000)
    @Max(value = 2100)
    private Integer birthYear;
}
