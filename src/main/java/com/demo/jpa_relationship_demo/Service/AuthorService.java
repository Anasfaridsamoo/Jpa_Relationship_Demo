package com.demo.jpa_relationship_demo.Service;

import com.demo.jpa_relationship_demo.Dto.Request.AuthorDto;
import com.demo.jpa_relationship_demo.Dto.Response.AuthorDtoResponse;

import java.util.List;

public interface AuthorService {
    AuthorDtoResponse createAuthor(AuthorDto authorDto);
    AuthorDtoResponse updateAuthor(AuthorDto authorDto, Integer authorId);
    AuthorDtoResponse getAuthorById(Integer authorId);
    void deleteAuthor(Integer authorId);
    List<AuthorDtoResponse> getAllAuthors();
}
