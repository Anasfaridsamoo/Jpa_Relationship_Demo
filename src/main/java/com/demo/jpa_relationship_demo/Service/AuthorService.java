package com.demo.jpa_relationship_demo.Service;

import com.demo.jpa_relationship_demo.Dto.AuthorDto;

import java.util.List;

public interface AuthorService {
    AuthorDto createAuthor(AuthorDto authorDto);
    AuthorDto updateAuthor(AuthorDto authorDto, Integer authorId);
    AuthorDto getAuthorById(Integer authorId);
    void deleteAuthor(Integer authorId);
    List<AuthorDto> getAllAuthors();
}
