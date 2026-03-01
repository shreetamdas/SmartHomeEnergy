import React, { useState } from 'react';
import Navbar from './Navbar';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';

const Login = () => {
  const [userId, setUserId] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const navigate = useNavigate();

  const handleInput = (event) => {
    const { name, value } = event.target;
    if (name === "userId") setUserId(value);
    if (name === "password") setPassword(value);
  };

  const handleSubmit = async (event) => {
  event.preventDefault();

  const data = {
    userId: userId,
    password: password
  };

  try {
    const response = await axios.post("http://localhost:8082/loginUser", data);

    if (response.data === false) {
      alert("Invalid credentials");
    } else {
      alert("Login Successful");

      const email = userId.trim().toLowerCase();

      if (email === "admin@gmail.com") {
        navigate("/admin");
      } 
      else if (email === "homeowner@gmail.com") {
        navigate("/homeowner");
      } 
      else if (email === "guest@gmail.com") {
        navigate("/home");
      } 
      else {
        alert("Role not recognized!");
      }
    }

  } catch (error) {
    console.error("Error:", error);
    alert("Something went wrong!");
  }
};


  return (
    <div>
      <Navbar />

      <div className="login-container">
        <form onSubmit={handleSubmit} className="login-form">
          <div className="heading">
            <p>Log In</p>
          </div>

          <div className="account">
            <input
              type="text"
              name="userId"
              placeholder="Enter Your Email"
              value={userId}
              onChange={handleInput}
              required
            />

            <div className="password-wrapper">
              <input
                type={showPassword ? "text" : "password"}
                name="password"
                placeholder="Enter Your Password"
                value={password}
                onChange={handleInput}
                required
              />

              <span
                className="eye-icon"
                onClick={() => setShowPassword(!showPassword)}
              >
                {showPassword ? "🙈" : "👁️"}
              </span>
            </div>

            <p>
              Don't have an account? <a href="/">Signup</a>
            </p>
          </div>

          <button type="submit">Login</button>
        </form>
      </div>
    </div>
  );
};

export default Login;
