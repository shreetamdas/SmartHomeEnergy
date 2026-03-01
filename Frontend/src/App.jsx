import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";

import Signup from "./LoginSignup/Signup";
import Login from "./LoginSignup/Login";
import Admin from "./LoginSignup/Admin";
import Homeowner from "./LoginSignup/Homeowner";
import Home from "./LoginSignup/Home";
import ManageDevices from "./LoginSignup/ManageDevices";

const App = () => {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Signup />} />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />

        <Route path="/admin" element={<Admin />} />
        <Route path="/homeowner" element={<Homeowner />} />
        <Route path="/home" element={<Home />} />

        <Route path="/manage-devices" element={<ManageDevices />} />
      </Routes>
    </Router>
  );
};

export default App;
