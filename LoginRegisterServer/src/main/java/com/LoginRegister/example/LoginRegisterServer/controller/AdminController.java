package com.LoginRegister.example.LoginRegisterServer.controller;

import com.LoginRegister.example.LoginRegisterServer.entity.Device;
import com.LoginRegister.example.LoginRegisterServer.entity.EnergyLog;
import com.LoginRegister.example.LoginRegisterServer.repository.DeviceRepository;
import com.LoginRegister.example.LoginRegisterServer.repository.EnergyLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private EnergyLogRepository energyLogRepository;

    // =========================
    // 1️⃣ VIEW ALL RUNNING DEVICES
    // =========================
    // Used in Admin Dashboard
    @GetMapping("/running-devices")
    public List<Device> getRunningDevices() {
        return deviceRepository.findByIsOnTrue();
    }

    // =========================
    // 2️⃣ VIEW ALL DEVICES (OPTIONAL)
    // =========================
    @GetMapping("/all-devices")
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    // =========================
    // 3️⃣ VIEW ENERGY USAGE OF A DEVICE (DETAILED)
    // =========================
    @GetMapping("/energy-usage/{deviceId}")
    public List<EnergyLog> getEnergyUsage(@PathVariable Long deviceId) {
        Device device = deviceRepository.findById(deviceId).orElseThrow();
        return energyLogRepository.findByDeviceOrderByTimestampAsc(device);
    }

    // =========================
    // 4️⃣ TOTAL ENERGY CONSUMED BY A DEVICE
    // =========================
    @GetMapping("/total-energy/{deviceId}")
    public double getTotalEnergy(@PathVariable Long deviceId) {
        Device device = deviceRepository.findById(deviceId).orElseThrow();
        return device.getEnergyConsumed();
    }
}
