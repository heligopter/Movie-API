package com.burgercode.movie_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.burgercode.movie_api.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    Page<Movie> findByReleaseYear(int releaseYear, Pageable pageable);
    Page<Movie> findByGenres_Id(Long genreId, Pageable pageable);
    Page<Movie> findByActors_Id(Long actorId, Pageable pageable);
    Page<Movie> findByGenres_NameIgnoreCase(String name, Pageable pageable);
    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
