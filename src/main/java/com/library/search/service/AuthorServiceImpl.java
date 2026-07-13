package com.library.search.service;

import com.library.search.exception.AuthorNotFoundException;
import com.library.search.exception.DuplicateAuthorException;
import com.library.search.model.dto.AuthorRequest;
import com.library.search.model.dto.AuthorResponse;
import com.library.search.model.entity.AuthorEntity;
import com.library.search.model.mapper.AuthorMapper;
import com.library.search.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    public AuthorResponse createAuthor(AuthorRequest request) {

        if (authorRepository.existsByFullName(request.getFullName())) {
            throw new DuplicateAuthorException(request.getFullName());
        }

        AuthorEntity entity = authorMapper.toEntity(request);

        return authorMapper.toResponse(authorRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthorResponse getAuthorById(Long id) {

        return authorMapper.toResponse(findAuthor(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AuthorResponse> getAllAuthors(Pageable pageable) {

        return authorRepository.findAll(pageable)
                .map(authorMapper::toResponse);
    }

    @Override
    public AuthorResponse updateAuthor(Long id, AuthorRequest request) {

        AuthorEntity author = findAuthor(id);

        authorMapper.updateEntity(request, author);

        return authorMapper.toResponse(authorRepository.save(author));
    }

    @Override
    public void deleteAuthor(Long id) {

        AuthorEntity author = findAuthor(id);

        authorRepository.delete(author);
    }

    private AuthorEntity findAuthor(Long id) {

        return authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException(id));
    }

}
