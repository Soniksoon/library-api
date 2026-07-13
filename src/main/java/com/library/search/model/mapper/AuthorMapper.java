package com.library.search.model.mapper;

import com.library.search.model.dto.AuthorRequest;
import com.library.search.model.dto.AuthorResponse;
import com.library.search.model.entity.AuthorEntity;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public AuthorEntity toEntity(AuthorRequest request) {

        if (request == null) {
            return null;
        }

        return AuthorEntity.builder()
                .fullName(request.getFullName())
                .birthYear(request.getBirthYear())
                .build();
    }

    public AuthorResponse toResponse(AuthorEntity entity) {

        if (entity == null) {
            return null;
        }

        return AuthorResponse.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .birthYear(entity.getBirthYear())
                .build();
    }

    public void updateEntity(AuthorRequest request, AuthorEntity entity) {

        entity.setFullName(request.getFullName());
        entity.setBirthYear(request.getBirthYear());
    }
}
