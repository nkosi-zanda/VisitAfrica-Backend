package com.paneotech.visitafrica.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews", indexes = {
    @Index(name = "idx_review_tour", columnList = "tour_id"),
    @Index(name = "idx_review_user", columnList = "user_id"),
})
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_id", nullable = false)
    private Tour tour;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer rating;

    @NotBlank @Column(nullable = false)
    private String title;

    @NotBlank @Column(columnDefinition = "TEXT", nullable = false)
    private String body;

    @Column(name = "travel_date")
    private LocalDate travelDate;

    @Column(name = "verified_booking")
    private Boolean verifiedBooking = false;

    @Column(name = "helpful_count")
    private Integer helpfulCount = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters & Setters
    public Long getId()                         { return id; }
    public void setId(Long id)                  { this.id = id; }
    public Tour getTour()                       { return tour; }
    public void setTour(Tour t)                 { this.tour = t; }
    public User getUser()                       { return user; }
    public void setUser(User u)                 { this.user = u; }
    public Integer getRating()                  { return rating; }
    public void setRating(Integer r)            { this.rating = r; }
    public String getTitle()                    { return title; }
    public void setTitle(String t)              { this.title = t; }
    public String getBody()                     { return body; }
    public void setBody(String b)               { this.body = b; }
    public LocalDate getTravelDate()            { return travelDate; }
    public void setTravelDate(LocalDate d)      { this.travelDate = d; }
    public Boolean getVerifiedBooking()         { return verifiedBooking; }
    public void setVerifiedBooking(Boolean v)   { this.verifiedBooking = v; }
    public Integer getHelpfulCount()            { return helpfulCount; }
    public void setHelpfulCount(Integer h)      { this.helpfulCount = h; }
    public LocalDateTime getCreatedAt()         { return createdAt; }
}
