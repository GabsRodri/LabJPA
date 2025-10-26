package com.example.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;

@Entity
public class Competitor implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String surname;
    private int age;
    private String telephone;
    private String cellphone;
    private String address;
    private String city;
    private String country;
    private boolean winner;

    @Column(nullable = false)
    private String password; // 🔹 para el login

    @Temporal(TemporalType.DATE)
    @Column(name = "created_at", updatable = false)
    private Calendar createdAt;

    @Temporal(TemporalType.DATE)
    @Column(name = "updated_at")
    private Calendar updatedAt;

    // 🔹 Relación con Producto (un competidor puede tener varios productos)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "competitor")
    private Set<Producto> products;

    @PrePersist
    public void onCreate() {
        this.createdAt = this.updatedAt = Calendar.getInstance();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Calendar.getInstance();
    }

    public Competitor() {}

    public Competitor(String name, String surname, int age, String telephone, String cellphone,
                      String address, String city, String country, boolean winner) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.telephone = telephone;
        this.cellphone = cellphone;
        this.address = address;
        this.city = city;
        this.country = country;
        this.winner = winner;
    }

    // --- Getters y Setters ---
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getCellphone() { return cellphone; }
    public void setCellphone(String cellphone) { this.cellphone = cellphone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public boolean isWinner() { return winner; }
    public void setWinner(boolean winner) { this.winner = winner; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Calendar getCreatedAt() { return createdAt; }
    public void setCreatedAt(Calendar createdAt) { this.createdAt = createdAt; }

    public Calendar getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Calendar updatedAt) { this.updatedAt = updatedAt; }

    public Set<Producto> getProducts() { return products; }
    public void setProducts(Set<Producto> products) { this.products = products; }
}
