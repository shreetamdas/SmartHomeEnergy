import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import Navbar from "./Navbar";

const ManageDevices = () => {
  const navigate = useNavigate();
  const userEmail = "homeowner@gmail.com"; // temp
  const [devices, setDevices] = useState([]);
  const [form, setForm] = useState({
    name: "",
    type: "",
    powerRating: ""
  });

  useEffect(() => {
    fetchDevices();
  }, []);

  const fetchDevices = async () => {
    const res = await axios.get(
      `http://localhost:8082/devices/user/${userEmail}`
    );
    setDevices(res.data);
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const addDevice = async (e) => {
    e.preventDefault();
    await axios.post(
      `http://localhost:8082/devices/add/${userEmail}`,
      form
    );
    setForm({ name: "", type: "", powerRating: "" });
    fetchDevices();
  };

  const deleteDevice = async (id) => {
    await axios.delete(`http://localhost:8082/devices/${id}`);
    fetchDevices();
  };

  return (
    <div>
      <Navbar />

      {/* 🔙 Back Button */}
      <button
        style={{ margin: "10px" }}
        onClick={() => navigate("/homeowner")}
      >
        ← Back to Dashboard
      </button>

      <h2>Manage Devices</h2>

      <form onSubmit={addDevice}>
        <input
          name="name"
          placeholder="Device Name"
          value={form.name}
          onChange={handleChange}
          required
        />
        <input
          name="type"
          placeholder="Device Type"
          value={form.type}
          onChange={handleChange}
          required
        />
        <input
          name="powerRating"
          placeholder="Power (Watts)"
          value={form.powerRating}
          onChange={handleChange}
          required
        />
        <button type="submit">Add Device</button>
      </form>

      <ul>
        {devices.map((d) => (
          <li key={d.id}>
            {d.name} ({d.type}) – {d.powerRating}W
            <button onClick={() => deleteDevice(d.id)}>Delete</button>
          </li>
        ))}
      </ul>
    </div>
  );
};

export default ManageDevices;
