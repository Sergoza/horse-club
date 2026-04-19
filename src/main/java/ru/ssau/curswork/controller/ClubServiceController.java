package ru.ssau.curswork.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import ru.ssau.curswork.dto.ClubServiceDto;
import ru.ssau.curswork.service.ClubServiceService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/services")
public class ClubServiceController {

    private final ClubServiceService service;

    public ClubServiceController(ClubServiceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ClubServiceDto>> getAllServices() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClubServiceDto> getServiceById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ClubServiceDto> createService(@RequestBody ClubServiceDto dto,
                                                        UriComponentsBuilder uriBuilder) {
        ClubServiceDto created = service.createService(dto);
        URI location = uriBuilder.path("/services/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClubServiceDto> updateService(@PathVariable Long id,
                                                        @RequestBody ClubServiceDto dto) {
        try {
            ClubServiceDto updated = service.updateService(id, dto);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        try {
            service.deleteService(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}