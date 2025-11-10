package com.demo.jpa_relationship_demo.Mapper;

import com.demo.jpa_relationship_demo.Dto.Request.BookDto;
import com.demo.jpa_relationship_demo.Dto.Response.BookDtoResponse;
import com.demo.jpa_relationship_demo.Entities.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDtoResponse bookToBookDtoRes(Book book);
    Book bookDtoReqToBook(BookDto bookDto);
}
