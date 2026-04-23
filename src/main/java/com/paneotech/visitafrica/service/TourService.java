package com.paneotech.visitafrica.service;

import com.paneotech.visitafrica.dto.*;
import com.paneotech.visitafrica.entity.*;
import com.paneotech.visitafrica.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class TourService {

    private final TourRepository  tourRepo;
    private final UserRepository  userRepo;
    private final ReviewRepository reviewRepo;

    public TourService(TourRepository tr, UserRepository ur, ReviewRepository rr) {
        this.tourRepo   = tr;
        this.userRepo   = ur;
        this.reviewRepo = rr;
    }

    // ─── Read ─────────────────────────────────────────────────────────────

    public PagedResponse<TourDto> searchTours(TourSearchRequest req) {
        Sort sort = switch (req.sortBy() != null ? req.sortBy() : "featured") {
            case "price_asc"  -> Sort.by("price").ascending();
            case "price_desc" -> Sort.by("price").descending();
            case "rating"     -> Sort.by("rating").descending();
            case "duration"   -> Sort.by("duration").ascending();
            case "newest"     -> Sort.by("createdAt").descending();
            default           -> Sort.by("featured").descending().and(Sort.by("rating").descending());
        };
        Pageable pageable = PageRequest.of(
            req.page() != null ? req.page() : 0,
            req.size() != null ? req.size() : 12,
            sort
        );
        Page<Tour> page = tourRepo.searchTours(
            blank(req.search()), blank(req.country()), blank(req.category()),
            blank(req.difficulty()), blank(req.bookingType()),
            req.minPrice(), req.maxPrice(), req.duration(), pageable
        );
        List<TourDto> dtos = page.getContent().stream().map(TourDto::from).toList();
        return new PagedResponse<>(dtos, page.getTotalElements(),
            page.getNumber(), page.getSize(), page.getTotalPages());
    }

    public List<TourDto> getFeatured() {
        return tourRepo.findByFeaturedTrueAndAvailableTrueOrderByRatingDesc()
            .stream().map(TourDto::from).toList();
    }

    public TourDto getById(Long id) {
        return TourDto.from(findOrThrow(id));
    }

    public TourDto getBySlug(String slug) {
        return TourDto.from(tourRepo.findBySlug(slug)
            .orElseThrow(() -> new EntityNotFoundException("Tour not found: " + slug)));
    }

    public List<TourDto> getByOperator(Long operatorId) {
        return tourRepo.findByOperatorIdOrderByCreatedAtDesc(operatorId)
            .stream().map(TourDto::from).toList();
    }

    // ─── Write ────────────────────────────────────────────────────────────

    @Transactional
    public TourDto create(TourCreateRequest req, String operatorEmail) {
        User operator = userRepo.findByEmail(operatorEmail)
            .orElseThrow(() -> new EntityNotFoundException("Operator not found"));

        Tour tour = new Tour();
        applyFields(tour, req);
        tour.setSlug(slugify(req.title()));
        tour.setOperator(operator);
        return TourDto.from(tourRepo.save(tour));
    }

    @Transactional
    public TourDto update(Long id, TourCreateRequest req, String operatorEmail) {
        Tour tour = findOrThrow(id);
        if (!tour.getOperator().getEmail().equals(operatorEmail)) {
            throw new AccessDeniedException("You don't own this tour");
        }
        applyFields(tour, req);
        return TourDto.from(tourRepo.save(tour));
    }

    @Transactional
    public void delete(Long id, String operatorEmail) {
        Tour tour = findOrThrow(id);
        if (!tour.getOperator().getEmail().equals(operatorEmail)) {
            throw new AccessDeniedException("You don't own this tour");
        }
        tourRepo.delete(tour);
    }

    /** Called after a new review is created — recalculates aggregate rating. */
    @Transactional
    public void recalculateRating(Long tourId) {
        Tour tour = findOrThrow(tourId);
        Double avg = reviewRepo.avgRatingByTourId(tourId);
        long cnt   = reviewRepo.countByTourId(tourId);
        tour.setRating(avg != null ? BigDecimal.valueOf(avg) : BigDecimal.ZERO);
        tour.setReviewCount((int) cnt);
        tourRepo.save(tour);
    }

    // ─── Helpers ─────────────────────────────────────────────────────────

    private Tour findOrThrow(Long id) {
        return tourRepo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Tour not found: " + id));
    }

    private void applyFields(Tour t, TourCreateRequest r) {
        t.setTitle(r.title());
        t.setDescription(r.description());
        t.setShortDescription(r.shortDescription());
        t.setPrice(r.price());
        t.setOriginalPrice(r.originalPrice());
        t.setDuration(r.duration());
        t.setDurationUnit(r.durationUnit() != null ? r.durationUnit() : "days");
        t.setLocation(r.location());
        t.setCountry(r.country());
        t.setRegion(r.region());
        t.setCategory(r.category());
        t.setDifficulty(r.difficulty() != null ? r.difficulty() : "Easy");
        t.setGroupSize(r.groupSize() != null ? r.groupSize() : 10);
        t.setMinAge(r.minAge() != null ? r.minAge() : 0);
        t.setIsInstantBook(r.isInstantBook() != null && r.isInstantBook());
        t.setBookingType(r.isInstantBook() != null && r.isInstantBook() ? "INSTANT" : "REQUEST_QUOTE");
        t.setFeatured(r.featured() != null && r.featured());
        t.setImages(r.images());
        t.setHighlights(r.highlights());
        t.setTags(r.tags());
        t.setAvailable(true);
    }

    private static String slugify(String input) {
        String normalised = Normalizer.normalize(input, Normalizer.Form.NFD)
            .replaceAll("[^\\p{ASCII}]", "");
        return normalised.toLowerCase(Locale.ROOT)
            .replaceAll("[^a-z0-9\\s-]", "")
            .trim()
            .replaceAll("\\s+", "-")
            + "-" + System.currentTimeMillis() % 10000;
    }

    private static String blank(String s) {
        return (s == null || s.isBlank()) ? null : s;
    }
}
