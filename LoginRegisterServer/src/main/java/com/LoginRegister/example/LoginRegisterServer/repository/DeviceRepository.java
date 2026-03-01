package com.LoginRegister.example.LoginRegisterServer.repository;

import com.LoginRegister.example.LoginRegisterServer.entity.Device;
import com.LoginRegister.example.LoginRegisterServer.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    // Existing functionality (KEEP this)
    List<Device> findByUser(Users user);

    // NEW: For Admin – fetch all running devices
    List<Device> findByIsOnTrue();
}
