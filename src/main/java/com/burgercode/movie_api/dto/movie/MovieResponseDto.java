package com.burgercode.movie_api.dto.movie;

import com.burgercode.movie_api.dto.genre.GenreSummaryDto;
import com.burgercode.movie_api.dto.actor.ActorSummaryDto;

import java.util.Set;

public class MovieResponseDto {
    
    private Long id;
    private String title;
    private Integer releaseYear;
    private Integer duration;
    private Set<GenreSummaryDto> genres;
    private Set<ActorSummaryDto> actors;

    public MovieResponseDto() {}

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public Integer getReleaseYear() {return releaseYear;}
    public void setReleaseYear(Integer releaseYear) {this.releaseYear = releaseYear;}

    public Integer getDuration() {return duration;}
    public void setDuration(Integer duration) {this.duration = duration;}

    public Set<GenreSummaryDto> getGenres() {return genres;}
    public void setGenres(Set<GenreSummaryDto> genres) {this.genres = genres;}

    public Set<ActorSummaryDto> getActors() {return actors;}
    public void setActors(Set<ActorSummaryDto> actors) {this.actors = actors;}
}
