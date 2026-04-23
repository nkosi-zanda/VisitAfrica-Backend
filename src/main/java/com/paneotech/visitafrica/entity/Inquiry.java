package com.paneotech.visitafrica.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "inquiries", indexes = {
    @Index(name = "idx_inquiry_operator", columnList = "operator_id"),
    @Index(name = "idx_inquiry_status",   columnList = "status"),
})
public class Inquiry {

    public enum Status { NEW, READ, REPLIED, CLOSED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_id")
    private Tour tour;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operator_id", nullable = false)
    private User operator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @NotBlank @Column(nullable = false)
    private String name;

    @Email @NotBlank @Column(nullable = false)
    private String email;

    private String phone;

    @NotBlank @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(name = "travel_date")
    private LocalDate travelDate;

    @Column(name = "group_size")
    private Integer groupSize;

    @Column(precision = 12, scale = 2)
    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.NEW;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters & Setters
    public Long getId()                       { return id; }
    public void setId(Long id)                { this.id = id; }
    public Tour getTour()                     { return tour; }
    public void setTour(Tour t)               { this.tour = t; }
    public User getOperator()                 { return operator; }
    public void setOperator(User o)           { this.operator = o; }
    public User getUser()                     { return user; }
    public void setUser(User u)               { this.user = u; }
    public String getName()                   { return name; }
    public void setName(String n)             { this.name = n; }
    public String getEmail()                  { return email; }
    public void setEmail(String e)            { this.email = e; }
    public String getPhone()                  { return phone; }
    public void setPhone(String p)            { this.phone = p; }
    public String getMessage()                { return message; }
    public void setMessage(String m)          { this.message = m; }
    public LocalDate getTravelDate()          { return travelDate; }
    public void setTravelDate(LocalDate d)    { this.travelDate = d; }
    public Integer getGroupSize()             { return groupSize; }
    public void setGroupSize(Integer g)       { this.groupSize = g; }
    public BigDecimal getBudget()             { return budget; }
    public void setBudget(BigDecimal b)       { this.budget = b; }
    public Status getStatus()                 { return status; }
    public void setStatus(Status s)           { this.status = s; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
}
