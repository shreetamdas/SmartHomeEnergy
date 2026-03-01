import React, { useEffect, useState } from "react";
import Navbar from "./Navbar";
import { useNavigate } from "react-router-dom";
import axios from "axios";

const Home = () => {
  const navigate = useNavigate();
  const userEmail = "homeowner@gmail.com"; // temporary

  const [devices, setDevices] = useState([]);
  const [totalEnergy, setTotalEnergy] = useState(0);

  // =========================
  // Fetch devices & energy
  // =========================
  const fetchEnergyData = async () => {
    const res = await axios.get(
      `http://localhost:8082/devices/user/${userEmail}`
    );

    setDevices(res.data);

    // Calculate total energy usage
    const total = res.data.reduce(
      (sum, device) => sum + device.energyConsumed,
      0
    );
    setTotalEnergy(total);
  };

  useEffect(() => {
    fetchEnergyData();
  }, []);

  // =========================
  // Logout
  // =========================
  const handleLogout = () => {
    navigate("/login");
  };

  return (
    <div>
      <Navbar />

      <div className="home-container">
        <h2>Welcome to Your Smart Home Dashboard</h2>

        {/* ========================= */}
        {/* Total Energy Usage */}
        {/* ========================= */}
        <p>
          Current Energy Usage:
          <span className="usage">
            {" "}
            {totalEnergy.toFixed(3)} kWh
          </span>
        </p>

        {/* ========================= */}
        {/* Device Status */}
        {/* ========================= */}
        <h3>Device Status</h3>

        {devices.length === 0 ? (
          <p>No devices added yet.</p>
        ) : (
          <ul>
            {devices.map((device) => (
              <li key={device.id}>
                <strong>{device.name}</strong> —{" "}
                <span
                  style={{
                    color: device.on ? "green" : "red",
                    fontWeight: "bold"
                  }}
                >
                  {device.on ? "ON" : "OFF"}
                </span>
              </li>
            ))}
          </ul>
        )}

        {/* ========================= */}
        {/* Buttons */}
        {/* ========================= */}
        <div className="home-buttons">
          <button id="refreshUsage" onClick={fetchEnergyData}>
            Refresh Usage
          </button>

          <button className="logout-btn" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </div>
    </div>
  );
};

export default Home;