package com.paneotech.visitafrica.repository;


import com.paneotech.visitafrica.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId);

    @Query("SELECT b FROM Booking b WHERE b.tour.operator.id = :operatorId ORDER BY b.createdAt DESC")
    List<Booking> findByOperatorIdOrderByCreatedAtDesc(@Param("operatorId") Long operatorId);

    long countByTourOperatorIdAndStatus(Long operatorId, Booking.Status status);

    @Query("SELECT COALESCE(SUM(b.totalPrice),0) FROM Booking b WHERE b.tour.operator.id = :operatorId AND b.status = 'CONFIRMED'")
    BigDecimal sumRevenueByOperatorId(@Param("operatorId") Long operatorId);
}