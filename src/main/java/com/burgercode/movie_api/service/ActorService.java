package com.burgercode.movie_api.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.burgercode.movie_api.dto.actor.ActorCreateDto;
import com.burgercode.movie_api.dto.actor.ActorPatchDto;
import com.burgercode.movie_api.dto.actor.ActorResponseDto;
import com.burgercode.movie_api.dto.movie.MovieSummaryDto;
import com.burgercode.movie_api.entity.Actor;
import com.burgercode.movie_api.entity.Movie;
import com.burgercode.movie_api.exception.NotFoundException;
import com.burgercode.movie_api.repository.ActorRepository;
import com.burgercode.movie_api.repository.MovieRepository;

import jakarta.validation.ValidationException;

@Service
@Transactional
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
    }

    // Create Actor
    public ActorResponseDto createActor(ActorCreateDto dto) {
        validateCreate(dto);

        Actor actor = new Actor();
        actor.setName(dto.getName());
        actor.setBirthDate(dto.getBirthDate());

        return toResponseDto(actorRepository.save(actor));
    }

    // Get all actors
    public Page<ActorResponseDto> findAll(String name, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);

        Page<Actor> actors = (name != null && !name.isBlank())
            ? actorRepository.findByNameContainingIgnoreCase(name, pageable)
            : actorRepository.findAll(pageable);
        
        return actors.map(this::toResponseDto);
    }

    // Find actor by ID
    public ActorResponseDto getById(Long id) {
        Actor actor = actorRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Actor not found"));
        return toResponseDto(actor);
    }

    // Patch Actor
    public ActorResponseDto patchActor(Long id, ActorPatchDto dto) {
        Actor actor = actorRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Actor not found"));
        
        if (dto.getName() != null) {
            if (dto.getName().isBlank()) {
                throw new ValidationException("Actor name cannot be blank");
            }
            actor.setName(dto.getName());
        }

        if (dto.getBirthDate() != null) {
            actor.setBirthDate(dto.getBirthDate());
        }

        return toResponseDto(actorRepository.save(actor));
    }

    // Delete Actor
    public void deleteActor(Long id, boolean force) {
        Actor actor = actorRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Actor not found"));

        Set<Movie> movies = actor.getMovies();

        if (!force && movies != null && !movies.isEmpty()) {
            String movieTitles = movies.stream()
                .map(Movie::getTitle).collect(Collectors.joining(", "));

            throw new ValidationException("Cannot delete actor with associated movies, which are: " + movieTitles);
        }

        if (actor.getMovies() != null) {
            for (Movie movie : actor.getMovies()) {
                movie.getActors().remove(actor);
            }
        }

        actorRepository.delete(actor);
    }
    
    // Mappers
    private ActorResponseDto toResponseDto(Actor actor) {
        Set<MovieSummaryDto> movies = actor.getMovies() == null ? Set.of()
            : actor.getMovies().stream()
                .map(m -> new MovieSummaryDto(
                    m.getId(),
                    m.getTitle(),
                    m.getReleaseYear()))
                .collect(Collectors.toSet());
        
        return new ActorResponseDto(
            actor.getId(),
            actor.getName(),
            actor.getBirthDate(),
            movies
        );
    }
    // Validation methods
    private void validateCreate(ActorCreateDto dto) {
        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new ValidationException("Actor name is required");
        }
    }
}
