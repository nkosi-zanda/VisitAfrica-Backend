package com.paneotech.visitafrica.repository;

import com.paneotech.visitafrica.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByTourIdOrderByCreatedAtDesc(Long tourId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.tour.id = :tourId")
    Double avgRatingByTourId(@Param("tourId") Long tourId);

    long countByTourId(Long tourId);
}
