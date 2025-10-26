package com.example.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Calendar;

/**
 * Entidad Producto asociada a Competitor.
 */
@Entity
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Double price;

    private String description;

    @Temporal(TemporalType.DATE)
    @Column(name = "created_at", updatable = false)
    private Calendar createdAt;

    @Temporal(TemporalType.DATE)
    @Column(name = "updated_at")
    private Calendar updatedAt;

    // 🔹 Relación con Competitor
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "competitor_id")  // Clave foránea en la tabla PRODUCTO
    private Competitor competitor;

    public Producto() {}

    public Producto(String name, Double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    @PrePersist
    public void onCreate() {
        this.createdAt = this.updatedAt = Calendar.getInstance();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Calendar.getInstance();
    }

    // Getters y setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }

    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Calendar getCreatedAt() { return createdAt; }

    public void setCreatedAt(Calendar createdAt) { this.createdAt = createdAt; }

    public Calendar getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(Calendar updatedAt) { this.updatedAt = updatedAt; }

    public Competitor getCompetitor() { return competitor; }

    public void setCompetitor(Competitor competitor) { this.competitor = competitor; }
}
