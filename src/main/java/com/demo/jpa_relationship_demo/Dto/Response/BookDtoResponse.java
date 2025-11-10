package com.demo.jpa_relationship_demo.Dto.Response;

import com.demo.jpa_relationship_demo.Dto.Request.AuthorDto;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookDtoResponse {
    private int id;
    private String title;
    private AuthorDtoResponse author;
}
