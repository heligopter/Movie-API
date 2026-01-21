package com.burgercode.movie_api.controller;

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

import com.burgercode.movie_api.dto.genre.GenreCreateDto;
import com.burgercode.movie_api.dto.genre.GenrePatchDto;
import com.burgercode.movie_api.dto.genre.GenreResponseDto;
import com.burgercode.movie_api.service.GenreService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Validated
@RestController
@RequestMapping("/movie-api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    // GET all genres
    @GetMapping
    public ResponseEntity<Page<GenreResponseDto>> getAllGenres(
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        Page<GenreResponseDto> result = genreService.findAll(page, size);
        return ResponseEntity.ok(result);
    }

    // GET genre by ID
    @GetMapping("/{id}")
    public ResponseEntity<GenreResponseDto> getGenreById(@PathVariable Long id) {
        GenreResponseDto genre = genreService.getGenreById(id);
        return ResponseEntity.ok(genre);
    }

    // POST new genre
    @PostMapping
    public ResponseEntity<GenreResponseDto> createGenre(
            @Valid @RequestBody GenreCreateDto dto) {
        GenreResponseDto created = genreService.createGenre(dto);
        return ResponseEntity.status(201).body(created);
    }

    // PATCH genre
    @PatchMapping("/{id}")
    public ResponseEntity<GenreResponseDto> patchGenre(
            @PathVariable Long id, 
            @Valid @RequestBody GenrePatchDto patch) {
          
        if (patch == null) {
            return ResponseEntity.badRequest().build();
        }

        GenreResponseDto patched = genreService.patchGenre(id, patch);
        return ResponseEntity.ok(patched);
    }

    // DELETE genre
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(
            @PathVariable Long id, 
            @RequestParam(defaultValue="false") boolean force) {
        genreService.delete(id, force);
        return ResponseEntity.noContent().build();
    }
}
