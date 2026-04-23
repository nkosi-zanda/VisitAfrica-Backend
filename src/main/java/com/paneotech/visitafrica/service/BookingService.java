package com.paneotech.visitafrica.service;

import com.paneotech.visitafrica.dto.*;
import com.paneotech.visitafrica.entity.*;
import com.paneotech.visitafrica.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

// ─── BookingService ───────────────────────────────────────────────────────────

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository  bookingRepo;
    private final TourRepository     tourRepo;
    private final UserRepository     userRepo;

    public BookingService(BookingRepository br, TourRepository tr, UserRepository ur) {
        this.bookingRepo = br;
        this.tourRepo    = tr;
        this.userRepo    = ur;
    }

    @Transactional
    public BookingDto create(BookingCreateRequest req, String userEmail) {
        Tour tour = tourRepo.findById(req.tourId())
            .orElseThrow(() -> new EntityNotFoundException("Tour not found: " + req.tourId()));

        User user = userRepo.findByEmail(userEmail).orElse(null);

        Booking booking = new Booking();
        booking.setTour(tour);
        booking.setUser(user);
        booking.setAdults(req.adults());
        booking.setChildren(req.children() != null ? req.children() : 0);
        booking.setStartDate(LocalDate.parse(req.startDate()));
        booking.setContactName(req.contactName());
        booking.setContactEmail(req.contactEmail());
        booking.setContactPhone(req.contactPhone());
        booking.setSpecialRequests(req.specialRequests());
        booking.setCurrency(tour.getCurrency());

        // Calculate price: children at 70%
        BigDecimal adultTotal    = tour.getPrice().multiply(BigDecimal.valueOf(req.adults()));
        BigDecimal childTotal    = tour.getPrice()
            .multiply(BigDecimal.valueOf(0.7))
            .multiply(BigDecimal.valueOf(booking.getChildren()))
            .setScale(2, RoundingMode.HALF_UP);
        booking.setTotalPrice(adultTotal.add(childTotal));

        // Instant-book tours confirm immediately
        booking.setStatus(tour.getIsInstantBook() ? Booking.Status.CONFIRMED : Booking.Status.PENDING);

        return BookingDto.from(bookingRepo.save(booking));
    }

    public List<BookingDto> getByUser(Long userId) {
        return bookingRepo.findByUserIdOrderByCreatedAtDesc(userId)
            .stream().map(BookingDto::from).toList();
    }

    public List<BookingDto> getByOperator(Long operatorId) {
        return bookingRepo.findByOperatorIdOrderByCreatedAtDesc(operatorId)
            .stream().map(BookingDto::from).toList();
    }

    @Transactional
    public BookingDto cancel(Long id, String userEmail) {
        Booking b = bookingRepo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Booking not found: " + id));
        if (b.getUser() != null && !b.getUser().getEmail().equals(userEmail)) {
            throw new SecurityException("Cannot cancel another user's booking");
        }
        b.setStatus(Booking.Status.CANCELLED);
        return BookingDto.from(bookingRepo.save(b));
    }
}

// ─── InquiryService ───────────────────────────────────────────────────────────
