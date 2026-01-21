package com.burgercode.movie_api.controller;

import org.springframework.web.bind.annotation.*;

import com.burgercode.movie_api.dto.actor.*;
import com.burgercode.movie_api.service.ActorService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;

@Validated
@RestController
@RequestMapping("/movie-api/actors")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }
    
    // POST - Create actor
    @PostMapping
    public ResponseEntity<ActorResponseDto> createActor(
            @Valid @RequestBody ActorCreateDto dto) {
        
        ActorResponseDto created = actorService.createActor(dto);
        return ResponseEntity.status(201).body(created);
    }
    
    // GET all actors
    @GetMapping
    public ResponseEntity<Page<ActorResponseDto>> findAll(
            @RequestParam(required=false) String name,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Max(100) int size) {
                
        Page<ActorResponseDto> result = actorService.findAll(name, page, size);        
        return ResponseEntity.ok(result);
    }

    // GET actor by ID
    @GetMapping("/{id}")
    public ResponseEntity<ActorResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(actorService.getById(id));
    }

    // PATCH - Partial update
    @PatchMapping("/{id}")
    public ResponseEntity<ActorResponseDto> patchActor(
            @PathVariable Long id, 
            @Valid @RequestBody ActorPatchDto patch) {

        ActorResponseDto patched = actorService.patchActor(id, patch);
        return ResponseEntity.ok(patched);
    }

    // DELETE actor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(
            @PathVariable Long id, 
            @RequestParam(defaultValue="false") boolean force) {
        
        actorService.deleteActor(id, force);
        return ResponseEntity.noContent().build();
    }
}
