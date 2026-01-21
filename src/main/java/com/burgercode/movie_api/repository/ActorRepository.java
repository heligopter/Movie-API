package com.burgercode.movie_api.repository;

import com.burgercode.movie_api.entity.Actor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ActorRepository extends JpaRepository<Actor, Long> {
    
    Page<Actor> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
