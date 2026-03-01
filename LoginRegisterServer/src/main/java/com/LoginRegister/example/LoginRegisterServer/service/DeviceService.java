package com.LoginRegister.example.LoginRegisterServer.service;

import com.LoginRegister.example.LoginRegisterServer.entity.Device;
import com.LoginRegister.example.LoginRegisterServer.entity.EnergyLog;
import com.LoginRegister.example.LoginRegisterServer.entity.Users;
import com.LoginRegister.example.LoginRegisterServer.repository.DeviceRepository;
import com.LoginRegister.example.LoginRegisterServer.repository.EnergyLogRepository;
import com.LoginRegister.example.LoginRegisterServer.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository deviceRepo;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private EnergyLogRepository energyLogRepo;

    // ======================
    // EXISTING FUNCTIONALITY
    // ======================

    public Device addDevice(Device device, String email) {
        Users user = usersRepo.findById(email).orElseThrow();
        device.setUser(user);
        device.setOn(false);
        device.setEnergyConsumed(0.0);
        return deviceRepo.save(device);
    }

    public List<Device> getDevices(String email) {
        Users user = usersRepo.findById(email).orElseThrow();
        return deviceRepo.findByUser(user);
    }

    public void deleteDevice(Long id) {
        deviceRepo.deleteById(id);
    }

    // ======================
    // NEW FUNCTIONALITY
    // ======================

    // Turn device ON / OFF
    public Device toggleDevice(Long deviceId, boolean turnOn) {
        Device device = deviceRepo.findById(deviceId).orElseThrow();

        if (turnOn) {
            device.setOn(true);
            device.setTurnedOnAt(LocalDateTime.now());
        } else {
            device.setOn(false);
        }

        return deviceRepo.save(device);
    }

    // Set time / energy limits
    public Device setLimits(Long deviceId, Double energyLimit, Integer timeLimit) {
        Device device = deviceRepo.findById(deviceId).orElseThrow();

        if (energyLimit != null) {
            device.setEnergyLimit(energyLimit);
        }
        if (timeLimit != null) {
            device.setTimeLimit(timeLimit);
        }

        return deviceRepo.save(device);
    }

    // For Admin: get all running devices
    public List<Device> getRunningDevices() {
        return deviceRepo.findByIsOnTrue();
    }

    // Log energy usage (used by scheduler)
    public void logEnergy(Device device, double energyUsed) {
        EnergyLog log = new EnergyLog(device, energyUsed);
        energyLogRepo.save(log);

        device.setEnergyConsumed(device.getEnergyConsumed() + energyUsed);
        deviceRepo.save(device);
    }
}
