package com.demo.jpa_relationship_demo.Dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class AuthorDto {
    @NotEmpty
    private String name;
}
