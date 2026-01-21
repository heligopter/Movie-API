package com.burgercode.movie_api.entity;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

@Entity
@Table(
    name = "actor",
    uniqueConstraints = @UniqueConstraint(columnNames = "name")
)
public class Actor {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private final Long id = null;

    @NotBlank(message="Actor name is required")
    private String name;

    @Past(message="Birth date must be in the past")
    private LocalDate birthDate;

    @ManyToMany(mappedBy="actors")
    private Set<Movie> movies;

    public Actor(){}
    
    public Long getId(){return id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public LocalDate getBirthDate(){return birthDate;}
    public void setBirthDate(LocalDate birthDate){this.birthDate=birthDate;}

    public Set<Movie> getMovies(){return movies;}
    public void setMovies(Set<Movie> movies){this.movies=movies;}
}
