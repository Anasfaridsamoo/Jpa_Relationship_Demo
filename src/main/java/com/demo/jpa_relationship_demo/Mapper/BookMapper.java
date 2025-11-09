package com.demo.jpa_relationship_demo.Mapper;

import com.demo.jpa_relationship_demo.Dto.BookDto;
import com.demo.jpa_relationship_demo.Entities.Author;
import com.demo.jpa_relationship_demo.Entities.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto bookToBookDto(Book book);
    Book bookDtoToBook(BookDto bookDto);
}
