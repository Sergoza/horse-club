package ru.ssau.curswork.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import ru.ssau.curswork.dto.RiderDto;
import ru.ssau.curswork.service.RiderService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/riders")
public class RiderController {

    private final RiderService riderService;

    public RiderController(RiderService riderService) {
        this.riderService = riderService;
    }

    @GetMapping
    public ResponseEntity<List<RiderDto>> getAllRiders() {
        return ResponseEntity.ok(riderService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RiderDto> getRiderById(@PathVariable Long id) {
        return riderService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RiderDto> createRider(@RequestBody RiderDto dto,
                                                UriComponentsBuilder uriBuilder) {
        RiderDto created = riderService.createRider(dto);
        URI location = uriBuilder.path("/riders/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RiderDto> updateRider(@PathVariable Long id,
                                                @RequestBody RiderDto dto) {
        try {
            RiderDto updated = riderService.updateRider(id, dto);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRider(@PathVariable Long id) {
        try {
            riderService.deleteRider(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}