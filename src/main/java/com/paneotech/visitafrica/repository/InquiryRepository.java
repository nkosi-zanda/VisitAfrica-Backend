package com.paneotech.visitafrica.repository;

import com.paneotech.visitafrica.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {

    List<Inquiry> findByOperatorIdOrderByCreatedAtDesc(Long operatorId);

    long countByOperatorIdAndStatus(Long operatorId, Inquiry.Status status);
}