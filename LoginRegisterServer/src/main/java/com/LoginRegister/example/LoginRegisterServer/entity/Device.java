package com.LoginRegister.example.LoginRegisterServer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic device info
    private String name;
    private String type;
    private double powerRating; // Watts

    // Ownership (already present – kept)
    @ManyToOne
    @JoinColumn(name = "user_email", referencedColumnName = "email")
    private Users user;

    // ======================
    // NEW FIELDS (Milestone 2)
    // ======================

    private boolean isOn = false;

    private Double energyLimit;   // kWh (nullable)
    private Integer timeLimit;    // minutes (nullable)

    private double energyConsumed = 0.0; // kWh

    private LocalDateTime turnedOnAt;

    // ======================
    // Constructors
    // ======================

    public Device() {}

    public Device(String name, String type, double powerRating, Users user) {
        this.name = name;
        this.type = type;
        this.powerRating = powerRating;
        this.user = user;
        this.isOn = false;
        this.energyConsumed = 0.0;
    }

    // ======================
    // Getters
    // ======================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPowerRating() {
        return powerRating;
    }

    public Users getUser() {
        return user;
    }

    public boolean isOn() {
        return isOn;
    }

    public Double getEnergyLimit() {
        return energyLimit;
    }

    public Integer getTimeLimit() {
        return timeLimit;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public LocalDateTime getTurnedOnAt() {
        return turnedOnAt;
    }

    // ======================
    // Setters
    // ======================

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPowerRating(double powerRating) {
        this.powerRating = powerRating;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public void setOn(boolean on) {
        isOn = on;
        if (on) {
            this.turnedOnAt = LocalDateTime.now();
        }
    }

    public void setEnergyLimit(Double energyLimit) {
        this.energyLimit = energyLimit;
    }

    public void setTimeLimit(Integer timeLimit) {
        this.timeLimit = timeLimit;
    }

    public void setEnergyConsumed(double energyConsumed) {
        this.energyConsumed = energyConsumed;
    }

    public void setTurnedOnAt(LocalDateTime turnedOnAt) {
        this.turnedOnAt = turnedOnAt;
    }
}