package com.demo.jpa_relationship_demo.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookDto {
    private int id;
    @NotEmpty
    private String title;
    @NotNull
    private AuthorDto author;
}
