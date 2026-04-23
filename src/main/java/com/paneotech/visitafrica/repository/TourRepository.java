package com.paneotech.visitafrica.repository;

import com.paneotech.visitafrica.entity.Tour;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface TourRepository extends JpaRepository<Tour, Long> {

    Optional<Tour> findBySlug(String slug);

    List<Tour> findByFeaturedTrueAndAvailableTrueOrderByRatingDesc();

    @Query("""
        SELECT t FROM Tour t
        WHERE t.available = true
          AND (:search IS NULL
               OR LOWER(t.title)    LIKE LOWER(CONCAT('%',:search,'%'))
               OR LOWER(t.location) LIKE LOWER(CONCAT('%',:search,'%'))
               OR LOWER(t.country)  LIKE LOWER(CONCAT('%',:search,'%')))
          AND (:country   IS NULL OR t.country   = :country)
          AND (:category  IS NULL OR t.category  = :category)
          AND (:difficulty IS NULL OR t.difficulty = :difficulty)
          AND (:bookingType IS NULL OR t.bookingType = :bookingType)
          AND (:minPrice  IS NULL OR t.price >= :minPrice)
          AND (:maxPrice  IS NULL OR t.price <= :maxPrice)
          AND (:duration  IS NULL OR t.duration <= :duration)
        """)
    Page<Tour> searchTours(
            @Param("search")      String search,
            @Param("country")     String country,
            @Param("category")    String category,
            @Param("difficulty")  String difficulty,
            @Param("bookingType") String bookingType,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice")    BigDecimal maxPrice,
            @Param("duration")    Integer duration,
            Pageable pageable
    );

    List<Tour> findByOperatorIdOrderByCreatedAtDesc(Long operatorId);

    long countByOperatorId(Long operatorId);
}
