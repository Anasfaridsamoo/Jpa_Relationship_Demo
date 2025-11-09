package com.demo.jpa_relationship_demo.Mapper;

import com.demo.jpa_relationship_demo.Dto.AuthorDto;
import com.demo.jpa_relationship_demo.Entities.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDto authorToAuthorDto(Author author);
    Author authorDtoToAuthor(AuthorDto authorDto);
}
