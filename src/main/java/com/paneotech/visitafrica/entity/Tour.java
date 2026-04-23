package com.paneotech.visitafrica.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tours", indexes = {
    @Index(name = "idx_tour_country",    columnList = "country"),
    @Index(name = "idx_tour_category",   columnList = "category"),
    @Index(name = "idx_tour_featured",   columnList = "featured"),
    @Index(name = "idx_tour_operator",   columnList = "operator_id"),
})
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Column(nullable = false)
    private String title;

    @NotBlank @Column(nullable = false, unique = true)
    private String slug;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "short_description", columnDefinition = "TEXT")
    private String shortDescription;

    @NotNull @DecimalMin("0.01")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "original_price", precision = 12, scale = 2)
    private BigDecimal originalPrice;

    @Column(nullable = false, length = 3)
    private String currency = "USD";

    @Min(1) @Column(nullable = false)
    private Integer duration;

    @Column(name = "duration_unit", nullable = false, length = 10)
    private String durationUnit = "days";

    @NotBlank @Column(nullable = false)
    private String location;

    @NotBlank @Column(nullable = false)
    private String country;

    private String region;

    @ElementCollection
    @CollectionTable(name = "tour_images", joinColumns = @JoinColumn(name = "tour_id"))
    @Column(name = "image_url")
    private List<String> images;

    @DecimalMin("0") @DecimalMax("5")
    @Column(precision = 3, scale = 2)
    private BigDecimal rating = BigDecimal.ZERO;

    @Column(name = "review_count")
    private Integer reviewCount = 0;

    @NotBlank @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String difficulty = "Easy";

    @Column(name = "group_size")
    private Integer groupSize = 10;

    @Column(name = "min_age")
    private Integer minAge = 0;

    @Column(name = "is_instant_book", nullable = false)
    private Boolean isInstantBook = false;

    @Column(name = "booking_type", nullable = false)
    private String bookingType = "REQUEST_QUOTE";

    @Column(nullable = false)
    private Boolean featured = false;

    @Column(nullable = false)
    private Boolean available = true;

    @ElementCollection
    @CollectionTable(name = "tour_highlights", joinColumns = @JoinColumn(name = "tour_id"))
    @Column(name = "highlight")
    private List<String> highlights;

    @ElementCollection
    @CollectionTable(name = "tour_tags", joinColumns = @JoinColumn(name = "tour_id"))
    @Column(name = "tag")
    private List<String> tags;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operator_id", nullable = false)
    private User operator;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = LocalDateTime.now(); }

    // ─── Getters & Setters (abbreviated for brevity — IDE generates rest) ──
    public Long getId()                       { return id; }
    public void setId(Long id)                { this.id = id; }
    public String getTitle()                  { return title; }
    public void setTitle(String t)            { this.title = t; }
    public String getSlug()                   { return slug; }
    public void setSlug(String s)             { this.slug = s; }
    public String getDescription()            { return description; }
    public void setDescription(String d)      { this.description = d; }
    public String getShortDescription()       { return shortDescription; }
    public void setShortDescription(String s) { this.shortDescription = s; }
    public BigDecimal getPrice()              { return price; }
    public void setPrice(BigDecimal p)        { this.price = p; }
    public BigDecimal getOriginalPrice()      { return originalPrice; }
    public void setOriginalPrice(BigDecimal p){ this.originalPrice = p; }
    public String getCurrency()               { return currency; }
    public void setCurrency(String c)         { this.currency = c; }
    public Integer getDuration()              { return duration; }
    public void setDuration(Integer d)        { this.duration = d; }
    public String getDurationUnit()           { return durationUnit; }
    public void setDurationUnit(String u)     { this.durationUnit = u; }
    public String getLocation()               { return location; }
    public void setLocation(String l)         { this.location = l; }
    public String getCountry()               { return country; }
    public void setCountry(String c)          { this.country = c; }
    public String getRegion()                { return region; }
    public void setRegion(String r)           { this.region = r; }
    public List<String> getImages()           { return images; }
    public void setImages(List<String> i)     { this.images = i; }
    public BigDecimal getRating()             { return rating; }
    public void setRating(BigDecimal r)       { this.rating = r; }
    public Integer getReviewCount()           { return reviewCount; }
    public void setReviewCount(Integer rc)    { this.reviewCount = rc; }
    public String getCategory()               { return category; }
    public void setCategory(String c)         { this.category = c; }
    public String getDifficulty()             { return difficulty; }
    public void setDifficulty(String d)       { this.difficulty = d; }
    public Integer getGroupSize()             { return groupSize; }
    public void setGroupSize(Integer g)       { this.groupSize = g; }
    public Integer getMinAge()               { return minAge; }
    public void setMinAge(Integer a)          { this.minAge = a; }
    public Boolean getIsInstantBook()         { return isInstantBook; }
    public void setIsInstantBook(Boolean b)   { this.isInstantBook = b; }
    public String getBookingType()            { return bookingType; }
    public void setBookingType(String b)      { this.bookingType = b; }
    public Boolean getFeatured()              { return featured; }
    public void setFeatured(Boolean f)        { this.featured = f; }
    public Boolean getAvailable()             { return available; }
    public void setAvailable(Boolean a)       { this.available = a; }
    public List<String> getHighlights()       { return highlights; }
    public void setHighlights(List<String> h) { this.highlights = h; }
    public List<String> getTags()             { return tags; }
    public void setTags(List<String> t)       { this.tags = t; }
    public User getOperator()                 { return operator; }
    public void setOperator(User o)           { this.operator = o; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
    public LocalDateTime getUpdatedAt()       { return updatedAt; }
}
