package com.burgercode.movie_api.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.burgercode.movie_api.entity.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    List<Genre> findByNameContainingIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
    
    Page<Genre> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
