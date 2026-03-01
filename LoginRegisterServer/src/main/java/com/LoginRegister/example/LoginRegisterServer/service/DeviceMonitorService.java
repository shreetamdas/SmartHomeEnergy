package com.LoginRegister.example.LoginRegisterServer.service;

import com.LoginRegister.example.LoginRegisterServer.entity.Device;
import com.LoginRegister.example.LoginRegisterServer.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@EnableScheduling
public class DeviceMonitorService {

    @Autowired
    private DeviceRepository deviceRepo;

    @Autowired
    private DeviceService deviceService;

    /**
     * This method runs every 1 minute.
     * It:
     * 1. Calculates energy usage
     * 2. Logs energy
     * 3. Checks time & energy limits
     * 4. Auto turns OFF devices if limits exceeded
     */
    @Scheduled(fixedRate = 60000) // 60,000 ms = 1 minute
    public void monitorDevices() {

        List<Device> runningDevices = deviceRepo.findByIsOnTrue();

        for (Device device : runningDevices) {

            // =========================
            // ENERGY CALCULATION
            // =========================
            // Energy per minute = (Watts → kW) / 60
            double energyPerMinute =
                    (device.getPowerRating() / 1000.0) / 60.0;

            // Log energy usage
            deviceService.logEnergy(device, energyPerMinute);

            // =========================
            // TIME LIMIT CHECK
            // =========================
            boolean timeLimitExceeded = false;
            if (device.getTimeLimit() != null && device.getTurnedOnAt() != null) {
                LocalDateTime offTime =
                        device.getTurnedOnAt().plusMinutes(device.getTimeLimit());
                timeLimitExceeded = LocalDateTime.now().isAfter(offTime);
            }

            // =========================
            // ENERGY LIMIT CHECK
            // =========================
            boolean energyLimitExceeded = false;
            if (device.getEnergyLimit() != null) {
                energyLimitExceeded =
                        device.getEnergyConsumed() >= device.getEnergyLimit();
            }

            // =========================
            // AUTO TURN OFF
            // =========================
            if (timeLimitExceeded || energyLimitExceeded) {
                device.setOn(false);
                deviceRepo.save(device);
            }
        }
    }
}