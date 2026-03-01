import React, { useState } from 'react'
import maain from "../Images/maain.webp"
import Navbar from './Navbar'
import { useNavigate } from 'react-router-dom'
import axios from 'axios'

const Signup = () => {

  const [data, setData] = useState({
    name: "",
    email: "",
    password: ""
  });

  const navigate = useNavigate();

  const handleInput = (event) => {
    const { name, value } = event.target;

    setData({
      ...data,
      [name]: value
    });
  };

  const handleSubmit = async (event) => {
    event.preventDefault();

    if (!data.name || !data.email || !data.password) {
      alert("Please enter all details!");
      return;
    }

    try {
      const response = await axios.post(
        "http://localhost:8082/addUser",
        data,
        {
          headers: {
            "Content-Type": "application/json"
          }
        }
      );

      console.log(response.data);

      alert("Signup Successfully!");
      navigate("/login");

    } catch (error) {
      console.error("Signup error:", error);
      alert("Signup failed!");
    }
  };

  return (
    <div>
      <Navbar />
      <div className='main-page'>
        <form onSubmit={handleSubmit}>
          <div className='heading'>
            <p>Sign Up</p>
          </div>

          <div className='account'>
            <input
              type='text'
              name='name'
              placeholder='Enter Your Name'
              value={data.name}
              onChange={handleInput}
            />

            <input
              type='email'
              name='email'
              placeholder='Enter Your Email'
              value={data.email}
              onChange={handleInput}
            />

            <input
              type='password'
              name='password'
              placeholder='Enter Your Password'
              value={data.password}
              onChange={handleInput}
            />

            <p>Already have an account ? <a href='/login'>Login</a></p>
          </div>

          <button type="submit">SignUp</button>
        </form>

        <div>
          <img src={maain} alt='image' />
        </div>
      </div>
    </div>
  )
}

export default Signup;
