package com.burgercode.movie_api.dto.movie;

import java.util.Set;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MovieCreateDto {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Release year is required")
    private Integer releaseYear;

    @NotNull(message = "Duration is required")
    private Integer duration;

    private Set<Long> genreIds;
    private Set<Long> actorIds;

    public MovieCreateDto() {}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public Integer getReleaseYear() {return releaseYear;}
    public void setReleaseYear(Integer releaseYear) {this.releaseYear = releaseYear;}

    public Integer getDuration() {return duration;}
    public void setDuration(Integer duration) {this.duration = duration;}

    public Set<Long> getGenreIds() {return genreIds;}
    public void setGenreIds(Set<Long> genreIds) {this.genreIds = genreIds;}

    public Set<Long> getActorIds() {return actorIds;}
    public void setActorIds(Set<Long> actorIds) {this.actorIds = actorIds;}
}
