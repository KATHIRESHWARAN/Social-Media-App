import React, { useState } from 'react';
import axios from 'axios';
import './CreateAccount.css';
import Header from '../Header/Header';
import Message from '../Components/Message';

const CreateAccount = () => {
  // Form state variables
  const [userName, setUserName] = useState('');
  const [password, setPassword] = useState('');
  const [emailId, setEmailId] = useState('');
  const [phoneNo, setPhoneNo] = useState('');
  const [date, setDate] = useState('');
  const [message, setMessage] = useState('');

  // Handle form submission
  const handleSubmit = (e) => {
    e.preventDefault();
    const formData = {
      userName,
      password,
      emailId,
      phoneNo,
      date,
    };

    axios.post('http://localhost:8080/socialmediaapp/createAccount', formData, {
        headers: {
          'Content-Type': 'application/json', // Set the Content-Type header
        },
      })
        .then((response) => {
          if (response.data.message) {
            setMessage(response.data.message); // Show server response message
          }
        })
        .catch((error) => {
          console.error('Error:', error);
          setMessage('An error occurred. Please try again later.');
        });
    };

  return (
    <div>
      <Header />
      <div className="form-container">
        <div className="form-box">
          <h2>Create Account</h2>
          <form onSubmit={handleSubmit}>
            <label htmlFor="userName">Username:</label>
            <input
              type="text"
              id="userName"
              name="userName"
              value={userName}
              onChange={(e) => setUserName(e.target.value)} // Manage state
              required
            />
            <br />

            <label htmlFor="password">Password:</label>
            <input
              type="password"
              id="password"
              name="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)} // Manage state
              required
            />
            <br />

            <label htmlFor="emailId">Email:</label>
            <input
              type="email"
              id="emailId"
              name="emailId"
              value={emailId}
              onChange={(e) => setEmailId(e.target.value)} // Manage state
              required
            />
            <br />

            <label htmlFor="phoneNo">Phone Number:</label>
            <input
              type="text"
              id="phoneNo"
              name="phoneNo"
              value={phoneNo}
              onChange={(e) => setPhoneNo(e.target.value)} // Manage state
              required
            />
            <br />

            <label htmlFor="date">Date of Birth:</label>
            <input
              type="text"
              id="date"
              name="date"
              value={date}
              placeholder="yyyy-mm-dd"
              onChange={(e) => setDate(e.target.value)} // Manage state
              required
            />
            <br />

            <button className='btn' type="submit">Create Account</button>
          </form>
          
          <Message message={message} />
        </div>
      </div>
    </div>
  );
};

export default CreateAccount;
