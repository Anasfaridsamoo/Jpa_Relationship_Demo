package com.demo.jpa_relationship_demo.Mapper;

import com.demo.jpa_relationship_demo.Dto.Request.AuthorDto;
import com.demo.jpa_relationship_demo.Dto.Response.AuthorDtoResponse;
import com.demo.jpa_relationship_demo.Entities.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDtoResponse authorToAuthorDtoRes(Author author);
    Author authorDtoReqToAuthor(AuthorDto authorDto);
}
