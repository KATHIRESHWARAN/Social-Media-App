import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Login.css';
import Header from '../Header/Header';
import Message from '../Components/Message';

const Login = () => {

    const [userName, setUserName] = useState('');
    const [password, setPassword] = useState('');
    const [message, setMessage] = useState('');
    const navigate = useNavigate();

    const handleSubmit = (e) => {
        e.preventDefault();

        const formData = {
            userName: userName,
            password: password
        };

    
        axios.post('http://localhost:8080/socialmediaapp/login', formData, {
            headers: {
                'Content-Type': 'application/json',
            }
        })
        .then(response => {
            if (response.data.message === "Login Successfully") {
                setMessage(response.data.message);
                sessionStorage.setItem("username", userName);
                navigate('/followingUserPost');
            }
            else{
                setMessage(response.data.message);
            }
            
        })
        .catch(error => {
            setMessage(error.message || "An error occurred"); 
        });
    };


    return (
        <div>
            <Header />
            <div id="wrapper">
                <form onSubmit={handleSubmit}>
                    <div className="main-content">
                        <div className="header">
                        <h2>Login</h2>
                        </div>
                        <div className="l-part">
                            <input
                                type="text"
                                placeholder="Username"
                                className="input-1"
                                value={userName}
                                onChange={(e) => setUserName(e.target.value)}
                            />
                        </div>
                        <div className="overlap-text">
                            <input
                            type="password"
                            placeholder="Password"
                            className="input-2"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            />
                        </div>
                        <button className='btn' type="submit">Login</button>
                    </div>
                    <Message message={message} />
                </form>
            </div>
        </div>
    );
};

export default Login;
