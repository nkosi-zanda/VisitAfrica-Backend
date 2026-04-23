package com.paneotech.visitafrica.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings", indexes = {
    @Index(name = "idx_booking_user",   columnList = "user_id"),
    @Index(name = "idx_booking_tour",   columnList = "tour_id"),
    @Index(name = "idx_booking_status", columnList = "status"),
})
public class Booking {

    public enum Status { PENDING, CONFIRMED, CANCELLED, COMPLETED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_id", nullable = false)
    private Tour tour;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @NotNull @DecimalMin("0")
    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Column(nullable = false, length = 3)
    private String currency = "USD";

    @Min(1) @Column(nullable = false)
    private Integer adults;

    @Min(0) @Column(nullable = false)
    private Integer children = 0;

    @NotNull @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "contact_name",  nullable = false)
    private String contactName;

    @Column(name = "contact_email", nullable = false)
    private String contactEmail;

    @Column(name = "contact_phone", nullable = false)
    private String contactPhone;

    @Column(name = "special_requests", columnDefinition = "TEXT")
    private String specialRequests;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = LocalDateTime.now(); }

    // Getters & Setters
    public Long getId()                           { return id; }
    public void setId(Long id)                    { this.id = id; }
    public User getUser()                         { return user; }
    public void setUser(User u)                   { this.user = u; }
    public Tour getTour()                         { return tour; }
    public void setTour(Tour t)                   { this.tour = t; }
    public Status getStatus()                     { return status; }
    public void setStatus(Status s)               { this.status = s; }
    public BigDecimal getTotalPrice()             { return totalPrice; }
    public void setTotalPrice(BigDecimal p)       { this.totalPrice = p; }
    public String getCurrency()                   { return currency; }
    public void setCurrency(String c)             { this.currency = c; }
    public Integer getAdults()                    { return adults; }
    public void setAdults(Integer a)              { this.adults = a; }
    public Integer getChildren()                  { return children; }
    public void setChildren(Integer c)            { this.children = c; }
    public LocalDate getStartDate()               { return startDate; }
    public void setStartDate(LocalDate d)         { this.startDate = d; }
    public String getContactName()                { return contactName; }
    public void setContactName(String n)          { this.contactName = n; }
    public String getContactEmail()               { return contactEmail; }
    public void setContactEmail(String e)         { this.contactEmail = e; }
    public String getContactPhone()               { return contactPhone; }
    public void setContactPhone(String p)         { this.contactPhone = p; }
    public String getSpecialRequests()            { return specialRequests; }
    public void setSpecialRequests(String s)      { this.specialRequests = s; }
    public LocalDateTime getCreatedAt()           { return createdAt; }
    public LocalDateTime getUpdatedAt()           { return updatedAt; }
}
