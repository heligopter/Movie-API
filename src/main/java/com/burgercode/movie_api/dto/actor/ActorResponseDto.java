package com.burgercode.movie_api.dto.actor;

import com.burgercode.movie_api.dto.movie.MovieSummaryDto;

import java.time.LocalDate;
import java.util.Set;

public class ActorResponseDto {

    private Long id;
    private String name;
    private LocalDate birthDate;
    private Set<MovieSummaryDto> movies;

    public ActorResponseDto() {}

    public ActorResponseDto(Long id, String name, LocalDate birthDate, Set<MovieSummaryDto> movies) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.movies = movies;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public LocalDate getBirthDate() {return birthDate;}
    public void setBirthDate(LocalDate birthDate) {this.birthDate = birthDate;}

    public Set<MovieSummaryDto> getMovies() {return movies;}
    public void setMovies(Set<MovieSummaryDto> movies) {this.movies = movies;}
}
