package com.burgercode.movie_api.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(
    name = "genre",
    uniqueConstraints = @UniqueConstraint(columnNames = "name")
)
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Genre name is required")
    @Column(nullable=false, unique=true)
    private String name;

    @ManyToMany(mappedBy="genres")
    @JsonIgnore
    private Set<Movie> movies = new HashSet<>();

    public Genre(){}

    public Long getId(){return id;}

    public String getName(){return name;}

    public void setName(String name){this.name=name;}

    public Set<Movie> getMovies(){return movies;}

    public void setMovies(Set<Movie> movies){this.movies=movies;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Genre)) return false;
        Genre genre = (Genre) o;
        return id != null && id.equals(genre.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
