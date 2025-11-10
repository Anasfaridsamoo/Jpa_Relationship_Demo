package com.demo.jpa_relationship_demo.Dto.Request;

import com.demo.jpa_relationship_demo.Dto.Response.BookDtoResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@Setter
@Getter
public class AuthorDto {
    private int id;
    @NotEmpty
    private String name;

}
