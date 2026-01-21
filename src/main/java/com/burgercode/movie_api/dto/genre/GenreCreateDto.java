package com.burgercode.movie_api.dto.genre;

import jakarta.validation.constraints.NotBlank;

public class GenreCreateDto {
    @NotBlank(message = "Genre name is required")
    private String name;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
}
