import React, { useEffect, useState } from "react";
import axios from "axios";
import Navbar from "./Navbar";
import { useNavigate } from "react-router-dom";

const Admin = () => {
  const navigate = useNavigate();

  const [runningDevices, setRunningDevices] = useState([]);
  const [energyLogs, setEnergyLogs] = useState([]);
  const [selectedDevice, setSelectedDevice] = useState(null);

  const [dailyEnergy, setDailyEnergy] = useState(0);
  const [dailyCost, setDailyCost] = useState(0);

  useEffect(() => {
    fetchRunningDevices();
    fetchAdminSummary();
  }, []);

  // =========================
  // Fetch running devices
  // =========================
  const fetchRunningDevices = async () => {
    const res = await axios.get(
      "http://localhost:8082/devices/running"
    );
    setRunningDevices(res.data);
  };

  // =========================
  // Fetch Admin Daily Summary
  // =========================
  const fetchAdminSummary = async () => {
    const res = await axios.get(
      "http://localhost:8082/devices/admin/summary"
    );

    setDailyEnergy(res.data.totalEnergy || 0);
    setDailyCost(res.data.dailyCost || 0);
  };

  // =========================
  // Fetch energy logs of a device
  // =========================
  const fetchEnergyLogs = async (deviceId) => {
    const res = await axios.get(
      `http://localhost:8082/admin/energy-usage/${deviceId}`
    );
    setEnergyLogs(res.data);
    setSelectedDevice(deviceId);
  };

  // =========================
  // CSV Downloads
  // =========================
  const downloadDeviceWiseCsv = () => {
    window.open(
      "http://localhost:8082/devices/admin/report/device-wise",
      "_blank"
    );
  };

  const downloadDateWiseCsv = () => {
    window.open(
      "http://localhost:8082/devices/admin/report/date-wise",
      "_blank"
    );
  };

  // =========================
  // Logout
  // =========================
  const handleLogout = () => {
    navigate("/login");
  };

  return (
    <div className="admin-container">
      <Navbar />

      <div className="admin-content">
        <h2>Admin Dashboard</h2>
        <p>Monitor running devices and energy consumption</p>

        {/* ========================= */}
        {/* DAILY SUMMARY SECTION */}
        {/* ========================= */}
        <div
          style={{
            border: "2px solid blue",
            padding: "15px",
            marginBottom: "20px",
            backgroundColor: "#f0f8ff"
          }}
        >
          <h3>Today's Household Energy Summary</h3>

          <p>
            Total Energy Used:{" "}
            <strong>{dailyEnergy.toFixed(4)} kWh</strong>
          </p>

          <p>
            Total Cost:{" "}
            <strong>₹ {dailyCost.toFixed(2)}</strong>
          </p>

          <div style={{ marginTop: "10px" }}>
            <button onClick={downloadDeviceWiseCsv}>
              Download Device-wise Daily Report
            </button>

            <button
              onClick={downloadDateWiseCsv}
              style={{ marginLeft: "10px" }}
            >
              Download Date-wise Report
            </button>
          </div>
        </div>

        {/* ========================= */}
        {/* Running Devices Section */}
        {/* ========================= */}
        <h3>Currently Running Devices</h3>

        {runningDevices.length === 0 ? (
          <p>No devices are currently running.</p>
        ) : (
          runningDevices.map((device) => (
            <div
              key={device.id}
              style={{
                border: "1px solid gray",
                padding: "10px",
                marginBottom: "10px",
              }}
            >
              <p><strong>Device:</strong> {device.name}</p>
              <p><strong>Type:</strong> {device.type}</p>
              <p><strong>Power:</strong> {device.powerRating} W</p>
              <p>
                <strong>Total Energy Used:</strong>{" "}
                {device.energyConsumed.toFixed(3)} kWh
              </p>

              <button
                onClick={() => fetchEnergyLogs(device.id)}
              >
                View Detailed Energy Usage
              </button>
            </div>
          ))
        )}

        {/* ========================= */}
        {/* Energy Logs Section */}
        {/* ========================= */}
        {selectedDevice && (
          <>
            <h3>Energy Usage Logs (Device ID: {selectedDevice})</h3>

            {energyLogs.length === 0 ? (
              <p>No energy logs available.</p>
            ) : (
              <table border="1" cellPadding="5">
                <thead>
                  <tr>
                    <th>Timestamp</th>
                    <th>Energy Used (kWh)</th>
                  </tr>
                </thead>
                <tbody>
                  {energyLogs.map((log) => (
                    <tr key={log.id}>
                      <td>{log.timestamp}</td>
                      <td>{log.energyUsed.toFixed(4)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </>
        )}

        <br />
        <button className="logout-btn" onClick={handleLogout}>
          Logout
        </button>
      </div>
    </div>
  );
};

export default Admin;