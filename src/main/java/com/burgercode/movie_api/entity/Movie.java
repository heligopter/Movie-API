package com.burgercode.movie_api.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(
    name = "movies",
    uniqueConstraints = @UniqueConstraint(columnNames = "name")
)
public class Movie {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Movie title is required")
    @Column(nullable=false)
    private String title;

    @NotNull(message="Release year is required")
    @Column(nullable=false)
    private Integer releaseYear;
    
    @NotNull(message="Duration is required")
    @Column(nullable=false)
    private Integer duration;

    @ManyToMany
    @JoinTable(
        name="movie_genres",
        joinColumns=@JoinColumn(name="movie_id"),
        inverseJoinColumns=@JoinColumn(name="genre_id")
    )
    @JsonIgnoreProperties("movies")
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name="movie_actors",
        joinColumns=@JoinColumn(name="movie_id"),
        inverseJoinColumns=@JoinColumn(name="actor_id")
    )
    @JsonIgnoreProperties("movies")
    private Set<Actor> actors = new HashSet<>();

    public Movie(){}

    public Long getId(){return id;}

    public String getTitle(){return title;}
    public void setTitle(String title){
        this.title=title;}

    public Integer getReleaseYear(){return releaseYear;}
    public void setReleaseYear(Integer releaseYear){
        this.releaseYear=releaseYear;}

    public Integer getDuration(){return duration;}
    public void setDuration(Integer duration){
        this.duration=duration;}

    public Set<Genre>getGenres(){return genres;}
    public void setGenres(Set<Genre> genres){
        this.genres=genres;}

    public Set<Actor> getActors(){return actors;}
    public void setActors(Set<Actor> actors){
        this.actors=actors;}
}
