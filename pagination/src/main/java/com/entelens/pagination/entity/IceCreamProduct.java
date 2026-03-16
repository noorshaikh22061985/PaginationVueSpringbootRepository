package com.entelens.pagination.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "icecream_product")
public class IceCreamProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String category;      // Candy Stick, Cup, Cone, Plate, Family Pack

    @Column(name = "serve_type", nullable = false, length = 50)
    private String serveType;     // Stick, Plate, Cup, Cone, Box

    @Column(nullable = false, length = 50)
    private String flavour;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal price;

    @Column(name = "is_available")
    private Boolean isAvailable = true;
    
    @Column(name = "image_url", length = 255)
    private String imageUrl;

    
	@Column(precision = 2, scale = 1)
    private BigDecimal rating;

    @Column(name = "rating_count")
    private Integer ratingCount;


    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /* Auto timestamp */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // ===== Constructors =====
    public IceCreamProduct() {}

    public IceCreamProduct(String name, String category, String serveType,
                           String flavour, BigDecimal price) {
        this.name = name;
        this.category = category;
        this.serveType = serveType;
        this.flavour = flavour;
        this.price = price;
    }

    // ===== Getters & Setters =====
    
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getServeType() {
        return serveType;
    }

    public String getFlavour() {
        return flavour;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setServeType(String serveType) {
        this.serveType = serveType;
    }

    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public BigDecimal getRating() {
		return rating;
	}

	public void setRating(BigDecimal rating) {
		this.rating = rating;
	}

	public Integer getRatingCount() {
		return ratingCount;
	}

	public void setRatingCount(Integer ratingCount) {
		this.ratingCount = ratingCount;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}