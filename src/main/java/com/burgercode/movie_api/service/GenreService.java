package com.burgercode.movie_api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.burgercode.movie_api.dto.genre.GenreCreateDto;
import com.burgercode.movie_api.dto.genre.GenrePatchDto;
import com.burgercode.movie_api.dto.genre.GenreResponseDto;
import com.burgercode.movie_api.entity.Genre;
import com.burgercode.movie_api.entity.Movie;
import com.burgercode.movie_api.exception.ConflictException;
import com.burgercode.movie_api.exception.NotFoundException;
import com.burgercode.movie_api.exception.ValidationException;
import com.burgercode.movie_api.repository.GenreRepository;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository=genreRepository;
    }

    // Create genre
    public GenreResponseDto createGenre(GenreCreateDto dto) {

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new ValidationException("Genre name is required");
        }

        if (genreRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new ConflictException("Genre already exists: " + dto.getName());
        }

        Genre genre = new Genre();
        genre.setName(dto.getName());

        return toResponseDto(genreRepository.save(genre));
    }

    // Get all genres
    public Page<GenreResponseDto> findAll(int page, int size) {
        return genreRepository.findAll(PageRequest.of(page, size))
            .map(this::toResponseDto);
    }

    // Find genre by ID
    public GenreResponseDto getGenreById(Long id) {
        Genre genre = genreRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Genre not found"));

        return toResponseDto(genre);
    }

    // Update genre
    public GenreResponseDto patchGenre(Long id, GenrePatchDto dto) {
        Genre genre = genreRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Genre not found"));

        if (dto.getName() != null) {
            if (dto.getName().isBlank()) {
                throw new ValidationException("Genre name cannot be blank");
            }

            if (genreRepository.existsByNameIgnoreCase(dto.getName())
                && !genre.getName().equalsIgnoreCase(dto.getName())) {
                throw new ConflictException("Genre already exists: " + dto.getName());
            }

            genre.setName(dto.getName());
        }

        return toResponseDto(genreRepository.save(genre));
    }

    // Delete Genre
    public void delete(Long id, boolean force) {
        Genre genre = genreRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Genre not found"));

        Set<Movie> movies = genre.getMovies();

        if (!force && movies != null && !movies.isEmpty()) {
            String movieTitles = movies.stream()
                .map(Movie::getTitle).collect(Collectors.joining(", "));
            
            throw new ConflictException("Cannot delete genre with associated movies, which are: " + movieTitles);
        }

        if (force && genre.getMovies() != null) {
            genre.getMovies().forEach(movie -> movie.getGenres().remove(genre));
        }

        genreRepository.delete(genre);
    }

    // Map entity to DTO
    private GenreResponseDto toResponseDto(Genre genre) {
        return new GenreResponseDto(genre.getId(), genre.getName());
    }
}
