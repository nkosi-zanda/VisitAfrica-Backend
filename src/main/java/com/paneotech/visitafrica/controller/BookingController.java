package com.paneotech.visitafrica.controller;

import com.paneotech.visitafrica.dto.*;
import com.paneotech.visitafrica.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ─── BookingController ────────────────────────────────────────────────────────

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bs) { this.bookingService = bs; }

    /** POST /api/bookings — authenticated user */
    @PostMapping
    public ResponseEntity<BookingDto> create(
        @Valid @RequestBody BookingCreateRequest req,
        Authentication auth
    ) {
        BookingDto booking = bookingService.create(req, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    /** GET /api/bookings/user/{userId} */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDto>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.getByUser(userId));
    }

    /** GET /api/bookings/operator/{operatorId} */
    @GetMapping("/operator/{operatorId}")
    public ResponseEntity<List<BookingDto>> byOperator(@PathVariable Long operatorId) {
        return ResponseEntity.ok(bookingService.getByOperator(operatorId));
    }

    /** PATCH /api/bookings/{id}/cancel */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<BookingDto> cancel(
        @PathVariable Long id,
        Authentication auth
    ) {
        return ResponseEntity.ok(bookingService.cancel(id, auth.getName()));
    }
}

// ─── InquiryController ───────────────────────────────────────────────────────

@RestController
@RequestMapping("/api/inquiries")
class InquiryController {

    private final InquiryService inquiryService;

    InquiryController(InquiryService is) { this.inquiryService = is; }

    /** POST /api/inquiries — public (no auth required) */
    @PostMapping
    public ResponseEntity<InquiryDto> create(@Valid @RequestBody InquiryCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inquiryService.create(req));
    }

    /** GET /api/inquiries/operator/{operatorId} */
    @GetMapping("/operator/{operatorId}")
    public ResponseEntity<List<InquiryDto>> byOperator(@PathVariable Long operatorId) {
        return ResponseEntity.ok(inquiryService.getByOperator(operatorId));
    }

    /** PATCH /api/inquiries/{id}/status */
    @PatchMapping("/{id}/status")
    public ResponseEntity<InquiryDto> updateStatus(
        @PathVariable Long id,
        @RequestBody StatusUpdateRequest req
    ) {
        return ResponseEntity.ok(inquiryService.updateStatus(id, req.status()));
    }

    public record StatusUpdateRequest(String status) {}
}
