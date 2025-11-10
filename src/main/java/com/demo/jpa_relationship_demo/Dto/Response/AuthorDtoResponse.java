package com.demo.jpa_relationship_demo.Dto.Response;

import com.demo.jpa_relationship_demo.Dto.Request.BookDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@NoArgsConstructor
@Setter
@Getter
public class AuthorDtoResponse {
    private int id;
    private String name;

}
