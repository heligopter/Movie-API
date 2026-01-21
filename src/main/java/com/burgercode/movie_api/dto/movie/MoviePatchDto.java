package com.burgercode.movie_api.dto.movie;

import java.util.Set;

public class MoviePatchDto {

    private String title;
    private Integer releaseYear;
    private Integer duration;
    private Set<Long> genreIds;
    private Set<Long> actorIds;
    private Set<Long> addGenreIds;
    private Set<Long> addActorIds;
    private Set<Long> removeGenreIds;
    private Set<Long> removeActorIds;

    public MoviePatchDto() {}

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

    public Set<Long> getAddGenreIds() {return addGenreIds;}
    public void setAddGenreIds(Set<Long> addGenreIds) {this.addGenreIds = addGenreIds;}

    public Set<Long> getRemoveGenreIds() {return removeGenreIds;}
    public void setRemoveGenreIds(Set<Long> removeGenreIds) {this.removeGenreIds = removeGenreIds;}

    public Set<Long> getAddActorIds() {return addActorIds;}
    public void setAddActorIds(Set<Long> addActorIds) {this.addActorIds = addActorIds;}

    public Set<Long> getRemoveActorIds() {return removeActorIds;}
    public void setRemoveActorIds(Set<Long> removeActorIds) {this.removeActorIds = removeActorIds;}
}
