package com.LoginRegister.example.LoginRegisterServer.controller;

import com.LoginRegister.example.LoginRegisterServer.entity.Device;
import com.LoginRegister.example.LoginRegisterServer.service.DeviceService;
import com.LoginRegister.example.LoginRegisterServer.service.DailySummaryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/devices")
@CrossOrigin(origins = "http://localhost:5173")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private DailySummaryService dailySummaryService;

    // =====================================================
    // EXISTING DEVICE ENDPOINTS
    // =====================================================

    @PostMapping("/add/{email}")
    public Device addDevice(
            @RequestBody Device device,
            @PathVariable String email) {
        return deviceService.addDevice(device, email);
    }

    @GetMapping("/user/{email}")
    public List<Device> getUserDevices(@PathVariable String email) {
        return deviceService.getDevices(email);
    }

    @DeleteMapping("/{id}")
    public void deleteDevice(@PathVariable Long id) {
        deviceService.deleteDevice(id);
    }

    @PutMapping("/toggle/{id}")
    public Device toggleDevice(
            @PathVariable Long id,
            @RequestParam boolean on) {
        return deviceService.toggleDevice(id, on);
    }

    @PutMapping("/limit/{id}")
    public Device setLimits(
            @PathVariable Long id,
            @RequestParam(required = false) Double energy,
            @RequestParam(required = false) Integer time) {
        return deviceService.setLimits(id, energy, time);
    }

    @GetMapping("/running")
    public List<Device> getRunningDevices() {
        return deviceService.getRunningDevices();
    }

    // =====================================================
    // DAILY SUMMARY ENDPOINTS
    // =====================================================

    @GetMapping("/summary/{email}")
    public Map<String, Object> getDailySummary(
            @PathVariable String email) {
        return dailySummaryService.getDailySummaryForUser(email);
    }

    @GetMapping("/admin/summary")
    public Map<String, Object> getAdminDailySummary() {
        return dailySummaryService.getDailySummaryForAdmin();
    }

    // =====================================================
    // CSV REPORTS
    // =====================================================

    // Homeowner (time-wise CSV)
    @GetMapping("/report/{email}")
    public ResponseEntity<byte[]> downloadUserCsv(
            @PathVariable String email) {

        String csvData =
                dailySummaryService.generateDailyCsvForUser(email);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=user_daily_energy_report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvData.getBytes());
    }

    // ✅ Admin Device-Wise Daily CSV
    @GetMapping("/admin/report/device-wise")
    public ResponseEntity<byte[]> downloadDeviceWiseReport() {

        String csvData =
                dailySummaryService.generateAdminDeviceWiseDailyCsv();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=device_wise_daily_report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvData.getBytes());
    }

    // ✅ Admin Date-Wise CSV
    @GetMapping("/admin/report/date-wise")
    public ResponseEntity<byte[]> downloadDateWiseReport() {

        String csvData =
                dailySummaryService.generateDateWiseCsv();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=date_wise_energy_report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvData.getBytes());
    }
}