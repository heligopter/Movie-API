package com.burgercode.movie_api.dto.actor;

import jakarta.validation.constraints.Past;

import java.time.LocalDate;
import java.util.Set;

public class ActorPatchDto {

    private String name;

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;

    private Set<Long> movieIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Set<Long> getMovieIds() {
        return movieIds;
    }

    public void setMovieIds(Set<Long> movieIds) {
        this.movieIds = movieIds;
    }
}
