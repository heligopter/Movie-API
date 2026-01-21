package com.burgercode.movie_api.controller;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.burgercode.movie_api.dto.actor.ActorSummaryDto;
import com.burgercode.movie_api.dto.movie.MovieCreateDto;
import com.burgercode.movie_api.dto.movie.MoviePatchDto;
import com.burgercode.movie_api.dto.movie.MovieResponseDto;
import com.burgercode.movie_api.service.MovieService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Validated
@RestController
@RequestMapping("/movie-api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Get all movies or filter by genre or year
    @GetMapping
    public ResponseEntity<Page<MovieResponseDto>> getMovies(
            @RequestParam(required=false) Long genre,
            @RequestParam(required=false) String genreName,
            @RequestParam(required=false) Integer year,
            @RequestParam(required=false) Long actor,
            @RequestParam(defaultValue="0") @Min(0) int page,
            @RequestParam(defaultValue="10") @Min(1) @Max(100) int size) {

        Page<MovieResponseDto> result;

        if (genre != null) {
            result = movieService.getMoviesByGenre(genre, page, size);
        }
        else if (genreName != null && !genreName.isBlank()) {
            result = movieService.getMoviesByGenreName(genreName, page, size);
        }
        else if (year != null) {
            result = movieService.getMoviesByReleaseYear(year, page, size);
        }
        else if (actor != null) {
            result = movieService.getMoviesByActor(actor, page, size);
        }
        else {
            result = movieService.getAllMovies(page, size);
        }

        return ResponseEntity.ok(result);
    }

    // Create movie
    @PostMapping
    public ResponseEntity<MovieResponseDto> createMovie(
            @RequestBody MovieCreateDto dto) {

        MovieResponseDto created = movieService.createMovie(dto);
        return ResponseEntity.status(201).body(created);
    }

    // Get movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDto> getMovieById(@PathVariable Long id) {
        MovieResponseDto movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    // Get actors in movie
    @GetMapping("/{movieId}/actors")
    public ResponseEntity<Set<ActorSummaryDto>> getActorsByMovie(@PathVariable Long movieId) {
        Set<ActorSummaryDto> actors = movieService.getActorsInMovie(movieId);
        return ResponseEntity.ok(actors);
    }

    // Search movies by partial title
    @GetMapping("/search")
    public ResponseEntity<Page<MovieResponseDto>> searchMovies(
            @RequestParam String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<MovieResponseDto> result = movieService.searchByTitle(title, page, size);
        return ResponseEntity.ok(result);
    }

    // Patch movie
    @PatchMapping("/{id}")
    public ResponseEntity<MovieResponseDto> patchMovie(
            @PathVariable Long id,
            @Valid @RequestBody MoviePatchDto dto) {
        
        MovieResponseDto updated = movieService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    // Delete movie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
