package ru.ssau.curswork.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import ru.ssau.curswork.dto.HorseDto;
import ru.ssau.curswork.service.HorseService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/horses")
public class HorseController {

    private final HorseService horseService;

    public HorseController(HorseService horseService) {
        this.horseService = horseService;
    }

    @GetMapping
    public ResponseEntity<List<HorseDto>> getAllHorses() {
        return ResponseEntity.ok(horseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HorseDto> getHorseById(@PathVariable Long id) {
        return horseService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HorseDto> createHorse(@RequestBody HorseDto dto,
                                                UriComponentsBuilder uriBuilder) {
        HorseDto created = horseService.createHorse(dto);
        URI location = uriBuilder.path("/horses/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HorseDto> updateHorse(@PathVariable Long id,
                                                @RequestBody HorseDto dto) {
        try {
            HorseDto updated = horseService.updateHorse(id, dto);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHorse(@PathVariable Long id) {
        try {
            horseService.deleteHorse(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}