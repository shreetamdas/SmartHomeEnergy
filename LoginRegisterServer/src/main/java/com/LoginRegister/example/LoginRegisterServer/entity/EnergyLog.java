package com.LoginRegister.example.LoginRegisterServer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "energy_logs")
public class EnergyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many logs belong to one device
    @ManyToOne
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;

    // Energy used during this log interval
    private double energyUsed; // kWh

    // Time when energy was recorded
    private LocalDateTime timestamp;

    // ======================
    // Constructors
    // ======================

    public EnergyLog() {
        this.timestamp = LocalDateTime.now();
    }

    public EnergyLog(Device device, double energyUsed) {
        this.device = device;
        this.energyUsed = energyUsed;
        this.timestamp = LocalDateTime.now();
    }

    // ======================
    // Getters
    // ======================

    public Long getId() {
        return id;
    }

    public Device getDevice() {
        return device;
    }

    public double getEnergyUsed() {
        return energyUsed;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // ======================
    // Setters
    // ======================

    public void setDevice(Device device) {
        this.device = device;
    }

    public void setEnergyUsed(double energyUsed) {
        this.energyUsed = energyUsed;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}