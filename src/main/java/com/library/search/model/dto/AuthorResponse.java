package com.library.search.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthorResponse {

    private Long id;

    private String fullName;

    private Integer birthYear;
}
