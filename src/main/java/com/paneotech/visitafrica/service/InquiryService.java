package com.paneotech.visitafrica.service;


import com.paneotech.visitafrica.dto.InquiryCreateRequest;
import com.paneotech.visitafrica.dto.InquiryDto;
import com.paneotech.visitafrica.entity.Inquiry;
import com.paneotech.visitafrica.entity.User;
import com.paneotech.visitafrica.repository.InquiryRepository;
import com.paneotech.visitafrica.repository.TourRepository;
import com.paneotech.visitafrica.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class InquiryService {

    private final InquiryRepository inquiryRepo;
    private final TourRepository tourRepo;
    private final UserRepository userRepo;

    InquiryService(InquiryRepository ir, TourRepository tr, UserRepository ur) {
        this.inquiryRepo = ir;
        this.tourRepo    = tr;
        this.userRepo    = ur;
    }

    @Transactional
    public InquiryDto create(InquiryCreateRequest req) {
        User operator = userRepo.findById(req.operatorId())
                .orElseThrow(() -> new EntityNotFoundException("Operator not found"));

        Inquiry inquiry = new Inquiry();
        inquiry.setOperator(operator);
        inquiry.setName(req.name());
        inquiry.setEmail(req.email());
        inquiry.setPhone(req.phone());
        inquiry.setMessage(req.message());
        inquiry.setGroupSize(req.groupSize());

        if (req.tourId() != null) {
            tourRepo.findById(req.tourId()).ifPresent(inquiry::setTour);
        }
        if (req.travelDate() != null && !req.travelDate().isBlank()) {
            inquiry.setTravelDate(LocalDate.parse(req.travelDate()));
        }
        if (req.budget() != null) {
            inquiry.setBudget(BigDecimal.valueOf(req.budget()));
        }

        return InquiryDto.from(inquiryRepo.save(inquiry));
    }

    public List<InquiryDto> getByOperator(Long operatorId) {
        return inquiryRepo.findByOperatorIdOrderByCreatedAtDesc(operatorId)
                .stream().map(InquiryDto::from).toList();
    }

    @Transactional
    public InquiryDto updateStatus(Long id, String status) {
        Inquiry inq = inquiryRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inquiry not found: " + id));
        inq.setStatus(Inquiry.Status.valueOf(status.toUpperCase()));
        return InquiryDto.from(inquiryRepo.save(inq));
    }
}
