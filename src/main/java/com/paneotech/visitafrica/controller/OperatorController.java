package com.paneotech.visitafrica.controller;

import com.paneotech.visitafrica.dto.*;
import com.paneotech.visitafrica.entity.Booking;
import com.paneotech.visitafrica.entity.Inquiry;
import com.paneotech.visitafrica.repository.*;
import com.paneotech.visitafrica.service.TourService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/operator")
@PreAuthorize("hasRole('OPERATOR')")
public class OperatorController {

    private final TourRepository    tourRepo;
    private final BookingRepository bookingRepo;
    private final InquiryRepository inquiryRepo;
    private final UserRepository    userRepo;

    public OperatorController(TourRepository tr, BookingRepository br,
                               InquiryRepository ir, UserRepository ur) {
        this.tourRepo    = tr;
        this.bookingRepo = br;
        this.inquiryRepo = ir;
        this.userRepo    = ur;
    }

    /** GET /api/operator/dashboard — aggregated stats for the operator */
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsDto> dashboard(Authentication auth) {
        Long operatorId = userRepo.findByEmail(auth.getName())
            .orElseThrow()
            .getId();

        long totalTours     = tourRepo.countByOperatorId(operatorId);
        long totalBookings  = bookingRepo.countByTourOperatorIdAndStatus(operatorId, Booking.Status.CONFIRMED)
                            + bookingRepo.countByTourOperatorIdAndStatus(operatorId, Booking.Status.PENDING);
        long totalInquiries = inquiryRepo.countByOperatorIdAndStatus(operatorId, Inquiry.Status.NEW)
                            + inquiryRepo.countByOperatorIdAndStatus(operatorId, Inquiry.Status.READ)
                            + inquiryRepo.countByOperatorIdAndStatus(operatorId, Inquiry.Status.REPLIED);
        BigDecimal revenue  = bookingRepo.sumRevenueByOperatorId(operatorId);
        long pendingBkgs    = bookingRepo.countByTourOperatorIdAndStatus(operatorId, Booking.Status.PENDING);
        long newInquiries   = inquiryRepo.countByOperatorIdAndStatus(operatorId, Inquiry.Status.NEW);

        // Average rating across operator's tours (simple approximation)
        double avgRating = tourRepo.findByOperatorIdOrderByCreatedAtDesc(operatorId)
            .stream()
            .filter(t -> t.getRating() != null)
            .mapToDouble(t -> t.getRating().doubleValue())
            .average()
            .orElse(0.0);

        return ResponseEntity.ok(new DashboardStatsDto(
            totalTours, totalBookings, totalInquiries,
            revenue != null ? revenue : BigDecimal.ZERO,
            pendingBkgs, newInquiries,
            Math.round(avgRating * 10.0) / 10.0
        ));
    }
}
