package com.LoginRegister.example.LoginRegisterServer.repository;

import com.LoginRegister.example.LoginRegisterServer.entity.EnergyLog;
import com.LoginRegister.example.LoginRegisterServer.entity.Device;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EnergyLogRepository extends JpaRepository<EnergyLog, Long> {

    // =========================
    // EXISTING METHODS
    // =========================

    // Fetch all energy logs for a specific device
    List<EnergyLog> findByDevice(Device device);

    // Fetch logs ordered by time – useful for charts
    List<EnergyLog> findByDeviceOrderByTimestampAsc(Device device);

    // Fetch logs between two timestamps (For daily summary)
    List<EnergyLog> findByTimestampBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    // Fetch logs of a specific user between two timestamps
    List<EnergyLog> findByDevice_User_EmailAndTimestampBetween(
            String email,
            LocalDateTime start,
            LocalDateTime end
    );

    // =========================================================
    // ✅ NEW: DEVICE-WISE DAILY ENERGY (GROUP BY DEVICE)
    // =========================================================

    @Query("""
           SELECT l.device.name, SUM(l.energyUsed)
           FROM EnergyLog l
           WHERE l.timestamp BETWEEN :start AND :end
           GROUP BY l.device.name
           """)
    List<Object[]> getDailyEnergyGroupedByDevice(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    // =========================================================
    // ✅ NEW: DATE-WISE TOTAL ENERGY (GROUP BY DATE)
    // =========================================================

    @Query("""
           SELECT FUNCTION('DATE', l.timestamp), SUM(l.energyUsed)
           FROM EnergyLog l
           GROUP BY FUNCTION('DATE', l.timestamp)
           ORDER BY FUNCTION('DATE', l.timestamp)
           """)
    List<Object[]> getEnergyGroupedByDate();
}