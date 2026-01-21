package com.burgercode.movie_api.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.burgercode.movie_api.dto.actor.ActorSummaryDto;
import com.burgercode.movie_api.dto.genre.GenreSummaryDto;
import com.burgercode.movie_api.dto.movie.MovieCreateDto;
import com.burgercode.movie_api.dto.movie.MoviePatchDto;
import com.burgercode.movie_api.dto.movie.MovieResponseDto;
import com.burgercode.movie_api.entity.Actor;
import com.burgercode.movie_api.entity.Genre;
import com.burgercode.movie_api.entity.Movie;
import com.burgercode.movie_api.exception.NotFoundException;
import com.burgercode.movie_api.exception.ValidationException;
import com.burgercode.movie_api.repository.ActorRepository;
import com.burgercode.movie_api.repository.GenreRepository;
import com.burgercode.movie_api.repository.MovieRepository;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final ActorRepository actorRepository;

    public MovieService(
        MovieRepository movieRepository,
        GenreRepository genreRepository,
        ActorRepository actorRepository) {
        this.movieRepository=movieRepository;
        this.genreRepository=genreRepository;
        this.actorRepository=actorRepository;
    }

    // Create Movie
    @Transactional
    public MovieResponseDto createMovie(MovieCreateDto dto) {
        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new ValidationException("Movie title is required");
        }

        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setReleaseYear(dto.getReleaseYear());
        movie.setDuration(dto.getDuration());

        if (dto.getGenreIds() != null && !dto.getGenreIds().isEmpty()) {
            movie.setGenres(fetchGenres(dto.getGenreIds()));
        }

        if (dto.getActorIds() != null && !dto.getActorIds().isEmpty()) {
            movie.setActors(fetchActors(dto.getActorIds()));
        }

        Movie saved = movieRepository.save(movie);
        return toResponseDto(saved);
    }

    // Find all movies
    public Page<MovieResponseDto> getAllMovies(int page, int size) {
        return movieRepository
            .findAll(PageRequest.of(page, size))
            .map(this::toResponseDto);
    }

    // Find by ID
    public MovieResponseDto getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Movie not found with ID " + id));

        return toResponseDto(movie);
    }

    // Find by genre ID
    public Page<MovieResponseDto> getMoviesByGenre(Long genreId, int page, int size) {
        if (!genreRepository.existsById(genreId)) {
            throw new NotFoundException("Genre not found with id " + genreId);
        }

        return movieRepository
            .findByGenres_Id(genreId, PageRequest.of(page, size))
            .map(this::toResponseDto);
    }

    // Find by genre name
    public Page<MovieResponseDto> getMoviesByGenreName(String name, int page, int size) {
        return movieRepository
            .findByGenres_NameIgnoreCase(name, PageRequest.of(page, size))
            .map(this::toResponseDto);
    }

    // Find by release year    
    public Page<MovieResponseDto> getMoviesByReleaseYear(int year, int page, int size) {
        return movieRepository
            .findByReleaseYear(year, PageRequest.of(page, size))
            .map(this::toResponseDto);
    }

    // Find by actor
    public Page<MovieResponseDto> getMoviesByActor(Long actorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findByActors_Id(actorId, pageable).map(this::toResponseDto);
    }

    // Get actors in movie
    public Set<ActorSummaryDto> getActorsInMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
            .orElseThrow(() -> new NotFoundException("Movie not found"));
        
        Set<Actor> actors = movie.getActors();

        if (actors == null || actors.isEmpty()) {
            throw new NotFoundException("No actors found for this movie");
        }

        return actors.stream()
            .map(a -> new ActorSummaryDto(a.getId(), a.getName()))
            .collect(Collectors.toSet());
    }

    // Search movies by partial title
    public Page<MovieResponseDto> searchByTitle(String title, int page, int size) {
        return movieRepository
            .findByTitleContainingIgnoreCase(title, PageRequest.of(page, size))
            .map(this::toResponseDto);
    }
    
    // Patch movie
    public MovieResponseDto update(Long id, MoviePatchDto dto) {
        Movie movie = movieRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Movie not found"));
        
        if (dto.getTitle() != null) movie.setTitle(dto.getTitle());
        if (dto.getReleaseYear() != null) movie.setReleaseYear(dto.getReleaseYear());
        if (dto.getDuration() != null) movie.setDuration(dto.getDuration());

        if (dto.getGenreIds() != null) movie.setGenres(fetchGenres(dto.getGenreIds()));
        if (dto.getAddGenreIds() != null) movie.getGenres().addAll(fetchGenres(dto.getAddGenreIds()));
        if (dto.getRemoveGenreIds() != null) movie.getGenres().removeAll(fetchGenres(dto.getRemoveGenreIds()));

        if (dto.getActorIds() != null) movie.setActors(fetchActors(dto.getActorIds()));
        if (dto.getAddActorIds() != null) movie.getActors().addAll(fetchActors(dto.getAddActorIds()));
        if (dto.getRemoveActorIds() != null) movie.getActors().removeAll(fetchActors(dto.getRemoveActorIds()));

        return toResponseDto(movieRepository.save(movie));
    }

    // Delete movie
    public void delete(Long id) {
        Movie movie = movieRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Movie not found"));
        
        // Remove relationships
        if (movie.getActors() != null) {
            movie.getActors().forEach(actor -> actor.getMovies().remove(movie));
        }
        if (movie.getGenres() != null) {
            movie.getGenres().forEach(genre -> genre.getMovies().remove(movie));
        }

        movieRepository.delete(movie);
    }
    
    // Helper methods
    private Set<Actor> fetchActors(Set<Long> ids) {
        return ids.stream()
            .map(id -> actorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Actor not found: " + id)))
            .collect(Collectors.toSet());
    }

    private Set<Genre> fetchGenres(Set<Long> ids) {
        return ids.stream()
            .map(id -> genreRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Genre not found: " + id)))
            .collect(Collectors.toSet());
    }

    private MovieResponseDto toResponseDto(Movie movie) {
        MovieResponseDto dto = new MovieResponseDto();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setReleaseYear(movie.getReleaseYear());
        dto.setDuration(movie.getDuration());

        if (movie.getGenres() != null) {
            dto.setGenres(movie.getGenres().stream()
                .map(g -> new GenreSummaryDto(g.getId(), g.getName()))
                .collect(Collectors.toSet()));
        }

        if (movie.getActors() != null) {
            dto.setActors(movie.getActors().stream()
                .map(a -> new ActorSummaryDto(a.getId(), a.getName()))
                .collect(Collectors.toSet()));
        }

        return dto;
    }
}
