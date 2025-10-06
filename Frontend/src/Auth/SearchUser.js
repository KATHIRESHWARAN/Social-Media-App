import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import "./SearchUser.css";
import Message from '../Components/Message';

const SearchUser = () => {
    const [userName, setUserName] = useState('');
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState('');
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);

        const formData = { userName };

        try {
            const response = await axios.post('http://localhost:8080/socialmediaapp/searchUser', formData, {
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (response.data === userName) {
                sessionStorage.setItem("searchUserName",userName);
                navigate('/viewOtherUserPost')
            } else {
                setMessage('User not found');
               
            }
        } catch (error) {
            setMessage('Error occurred while searching for the user');
            
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container">
            <h2>Search Users</h2>
            <form onSubmit={handleSubmit}>
                <label htmlFor="userName">Username:</label>
                <input
                    type="text"
                    id="userName"
                    name="userName"
                    value={userName}
                    onChange={(e) => setUserName(e.target.value)} 
                    required
                />
                <br />
                <button type="submit" disabled={loading}>
                    {loading ? 'Searching...' : 'Search'}
                </button>
            </form>
            <Message message={message} />
        </div>
    );
};

export default SearchUser;
