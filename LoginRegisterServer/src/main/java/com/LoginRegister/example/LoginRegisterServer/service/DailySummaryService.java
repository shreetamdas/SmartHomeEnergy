package com.LoginRegister.example.LoginRegisterServer.service;

import com.LoginRegister.example.LoginRegisterServer.entity.EnergyLog;
import com.LoginRegister.example.LoginRegisterServer.repository.EnergyLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DailySummaryService {

    @Autowired
    private EnergyLogRepository energyLogRepository;

    // Electricity rate per unit (1 kWh = ₹6)
    private static final double RATE_PER_UNIT = 6.0;

    // =====================================================
    // HOMEOWNER DAILY SUMMARY
    // =====================================================
    public Map<String, Object> getDailySummaryForUser(String email) {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        List<EnergyLog> logs =
                energyLogRepository
                        .findByDevice_User_EmailAndTimestampBetween(
                                email,
                                startOfDay,
                                endOfDay
                        );

        double totalEnergy = logs.stream()
                .mapToDouble(EnergyLog::getEnergyUsed)
                .sum();

        double dailyCost = totalEnergy * RATE_PER_UNIT;

        Map<String, Object> response = new HashMap<>();
        response.put("totalEnergy", totalEnergy);
        response.put("dailyCost", dailyCost);

        return response;
    }

    // =====================================================
    // ADMIN DAILY SUMMARY (ALL USERS)
    // =====================================================
    public Map<String, Object> getDailySummaryForAdmin() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        List<EnergyLog> logs =
                energyLogRepository
                        .findByTimestampBetween(
                                startOfDay,
                                endOfDay
                        );

        double totalEnergy = logs.stream()
                .mapToDouble(EnergyLog::getEnergyUsed)
                .sum();

        double dailyCost = totalEnergy * RATE_PER_UNIT;

        Map<String, Object> response = new HashMap<>();
        response.put("totalEnergy", totalEnergy);
        response.put("dailyCost", dailyCost);

        return response;
    }

    // =====================================================
    // HOMEOWNER CSV (TIME-WISE)
    // =====================================================
    public String generateDailyCsvForUser(String email) {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        List<EnergyLog> logs =
                energyLogRepository
                        .findByDevice_User_EmailAndTimestampBetween(
                                email,
                                startOfDay,
                                endOfDay
                        );

        StringBuilder sb = new StringBuilder();
        sb.append("Timestamp,Energy Used (kWh)\n");

        for (EnergyLog log : logs) {
            sb.append(log.getTimestamp())
                    .append(",")
                    .append(log.getEnergyUsed())
                    .append("\n");
        }

        return sb.toString();
    }

    // =====================================================
    // ✅ ADMIN DEVICE-WISE DAILY CSV (NEW)
    // =====================================================
    public String generateAdminDeviceWiseDailyCsv() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        List<Object[]> results =
                energyLogRepository
                        .getDailyEnergyGroupedByDevice(
                                startOfDay,
                                endOfDay
                        );

        StringBuilder sb = new StringBuilder();
        sb.append("Device Name,Total Energy Used (kWh)\n");

        for (Object[] row : results) {
            String deviceName = (String) row[0];
            Double totalEnergy = (Double) row[1];

            sb.append(deviceName)
                    .append(",")
                    .append(totalEnergy)
                    .append("\n");
        }

        return sb.toString();
    }

    // =====================================================
    // ✅ DATE-WISE ENERGY CSV (NEW)
    // =====================================================
    public String generateDateWiseCsv() {

        List<Object[]> results =
                energyLogRepository.getEnergyGroupedByDate();

        StringBuilder sb = new StringBuilder();
        sb.append("Date,Total Energy Used (kWh)\n");

        for (Object[] row : results) {
            Object date = row[0];
            Double totalEnergy = (Double) row[1];

            sb.append(date)
                    .append(",")
                    .append(totalEnergy)
                    .append("\n");
        }

        return sb.toString();
    }
}