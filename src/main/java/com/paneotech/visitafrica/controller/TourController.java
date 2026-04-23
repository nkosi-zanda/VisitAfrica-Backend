package com.paneotech.visitafrica.controller;

import com.paneotech.visitafrica.dto.*;
import com.paneotech.visitafrica.service.TourService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourController {

    private final TourService tourService;

    public TourController(TourService ts) { this.tourService = ts; }

    /**
     * GET /api/tours
     * Query params: search, country, category, difficulty, bookingType,
     *               minPrice, maxPrice, duration, sortBy, page, size
     */
    @GetMapping
    public ResponseEntity<PagedResponse<TourDto>> search(
        @RequestParam(required = false) String     search,
        @RequestParam(required = false) String     country,
        @RequestParam(required = false) String     category,
        @RequestParam(required = false) String     difficulty,
        @RequestParam(required = false) String     bookingType,
        @RequestParam(required = false) BigDecimal minPrice,
        @RequestParam(required = false) BigDecimal maxPrice,
        @RequestParam(required = false) Integer    duration,
        @RequestParam(defaultValue = "featured")   String  sortBy,
        @RequestParam(defaultValue = "0")          Integer page,
        @RequestParam(defaultValue = "12")         Integer size
    ) {
        TourSearchRequest req = new TourSearchRequest(
            search, country, category, difficulty, bookingType,
            minPrice, maxPrice, duration, sortBy, page, size
        );
        return ResponseEntity.ok(tourService.searchTours(req));
    }

    /** GET /api/tours/featured */
    @GetMapping("/featured")
    public ResponseEntity<List<TourDto>> featured() {
        return ResponseEntity.ok(tourService.getFeatured());
    }

    /** GET /api/tours/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<TourDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(tourService.getById(id));
    }

    /** GET /api/tours/slug/{slug} */
    @GetMapping("/slug/{slug}")
    public ResponseEntity<TourDto> getBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(tourService.getBySlug(slug));
    }

    /** POST /api/tours — OPERATOR only */
    @PostMapping
    public ResponseEntity<TourDto> create(
        @Valid @RequestBody TourCreateRequest req,
        Authentication auth
    ) {
        TourDto created = tourService.create(req, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** PUT /api/tours/{id} — OPERATOR only (own tours) */
    @PutMapping("/{id}")
    public ResponseEntity<TourDto> update(
        @PathVariable Long id,
        @Valid @RequestBody TourCreateRequest req,
        Authentication auth
    ) {
        return ResponseEntity.ok(tourService.update(id, req, auth.getName()));
    }

    /** DELETE /api/tours/{id} — OPERATOR only (own tours) */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
        @PathVariable Long id,
        Authentication auth
    ) {
        tourService.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }

    /** GET /api/tours/operator/{operatorId} */
    @GetMapping("/operator/{operatorId}")
    public ResponseEntity<List<TourDto>> byOperator(@PathVariable Long operatorId) {
        return ResponseEntity.ok(tourService.getByOperator(operatorId));
    }
}
