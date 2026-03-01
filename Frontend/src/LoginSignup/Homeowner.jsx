import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import Navbar from "./Navbar";

const Homeowner = () => {
  const navigate = useNavigate();

  // ⚠ Later replace with localStorage after login
  const userEmail = "homeowner@gmail.com";

  const [devices, setDevices] = useState([]);
  const [limits, setLimits] = useState({});

  // ✅ NEW STATES
  const [dailyEnergy, setDailyEnergy] = useState(0);
  const [dailyCost, setDailyCost] = useState(0);

  // =========================
  // Load devices + summary
  // =========================
  useEffect(() => {
    fetchDevices();
    fetchDailySummary();
  }, []);

  const fetchDevices = async () => {
    const res = await axios.get(
      `http://localhost:8082/devices/user/${userEmail}`
    );
    setDevices(res.data);
  };

  // ✅ Fetch Daily Summary
  const fetchDailySummary = async () => {
    const res = await axios.get(
      `http://localhost:8082/devices/summary/${userEmail}`
    );

    setDailyEnergy(res.data.totalEnergy || 0);
    setDailyCost(res.data.dailyCost || 0);
  };

  // =========================
  // Toggle ON / OFF
  // =========================
  const toggleDevice = async (id, currentState) => {
    await axios.put(
      `http://localhost:8082/devices/toggle/${id}?on=${!currentState}`
    );
    fetchDevices();
    fetchDailySummary(); // refresh summary
  };

  // =========================
  // Handle limit inputs
  // =========================
  const handleLimitChange = (id, field, value) => {
    setLimits({
      ...limits,
      [id]: {
        ...limits[id],
        [field]: value
      }
    });
  };

  const saveLimits = async (id) => {
    const energy = limits[id]?.energy || "";
    const time = limits[id]?.time || "";

    await axios.put(
      `http://localhost:8082/devices/limit/${id}?energy=${energy}&time=${time}`
    );
    fetchDevices();
  };

  // =========================
  // CSV Download
  // =========================
  const downloadCsv = () => {
    window.open(
      `http://localhost:8082/devices/report/${userEmail}`,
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
    <div>
      <Navbar />

      <div className="homeowner-container">
        <h2>Homeowner Dashboard</h2>
        <p>Control your devices and monitor energy usage</p>

        {/* ========================= */}
        {/* ✅ DAILY SUMMARY SECTION */}
        {/* ========================= */}
        <div
          style={{
            border: "2px solid green",
            padding: "15px",
            marginBottom: "20px",
            backgroundColor: "#f5fff5"
          }}
        >
          <h3>Today's Energy Summary</h3>
          <p>
            Total Energy Used:{" "}
            <strong>{dailyEnergy.toFixed(4)} kWh</strong>
          </p>
          <p>
            Daily Cost:{" "}
            <strong>₹ {dailyCost.toFixed(2)}</strong>
          </p>

          <button onClick={downloadCsv}>
            Download Daily CSV Report
          </button>
        </div>

        {/* ========================= */}
        {/* Device List */}
        {/* ========================= */}
        {devices.length === 0 ? (
          <p>No devices added yet.</p>
        ) : (
          devices.map((device) => (
            <div
              key={device.id}
              style={{
                border: "1px solid gray",
                padding: "10px",
                marginBottom: "10px"
              }}
            >
              <h4>{device.name}</h4>
              <p>Type: {device.type}</p>
              <p>Power: {device.powerRating} W</p>
              <p>Status: <strong>{device.on ? "ON" : "OFF"}</strong></p>
              <p>
                Energy Used:{" "}
                <strong>{device.energyConsumed.toFixed(4)} kWh</strong>
              </p>

              <button
                onClick={() => toggleDevice(device.id, device.on)}
              >
                {device.on ? "Turn OFF" : "Turn ON"}
              </button>

              {/* ========================= */}
              {/* Limits */}
              {/* ========================= */}
              <div style={{ marginTop: "10px" }}>
                <input
                  type="number"
                  placeholder="Energy limit (kWh)"
                  onChange={(e) =>
                    handleLimitChange(device.id, "energy", e.target.value)
                  }
                />

                <input
                  type="number"
                  placeholder="Time limit (minutes)"
                  onChange={(e) =>
                    handleLimitChange(device.id, "time", e.target.value)
                  }
                />

                <button onClick={() => saveLimits(device.id)}>
                  Save Limits
                </button>
              </div>
            </div>
          ))
        )}

        {/* ========================= */}
        {/* Navigation Buttons */}
        {/* ========================= */}
        <div className="homeowner-buttons">
          <button onClick={() => navigate("/manage-devices")}>
            Manage Devices
          </button>

          <button className="logout-btn" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </div>
    </div>
  );
};

export default Homeowner;