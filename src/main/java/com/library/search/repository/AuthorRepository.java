package com.library.search.repository;

import com.library.search.model.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {

    boolean existsByFullName(String fullName);

}
