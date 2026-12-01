package com.carrental.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cars")
public class Car {

    public static final String DEFAULT_IMAGE = "/images/cars/default-car.jpg";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String brand;

    @NotBlank
    @Column(nullable = false)
    private String model;

    @Min(1990)
    @Max(2027)
    @Column(nullable = false)
    private int year;

    @NotBlank
    @Column(name = "license_plate", unique = true, nullable = false)
    private String licensePlate;

    @NotNull
    @DecimalMin("1.0")
    @Column(name = "daily_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal dailyPrice;

    @NotBlank
    @Column(nullable = false)
    private String transmission;

    @NotBlank
    @Column(name = "fuel_type", nullable = false)
    private String fuelType;

    @Min(2)
    @Max(9)
    @Column(nullable = false)
    private int seats;

    @Column(nullable = false)
    private boolean available = true;

    @Column(name = "image_url", length = 1000)
    private String imageUrl;

    public Car() {}

    @PrePersist
    @PreUpdate
    public void ensureDefaultImage() {
        if (this.imageUrl == null || this.imageUrl.isBlank()) {
            this.imageUrl = DEFAULT_IMAGE;
        } else {
            this.imageUrl = this.imageUrl.trim();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public BigDecimal getDailyPrice() { return dailyPrice; }
    public void setDailyPrice(BigDecimal dailyPrice) { this.dailyPrice = dailyPrice; }

    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}