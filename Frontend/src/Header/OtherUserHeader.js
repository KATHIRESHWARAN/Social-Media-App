import React from 'react';
import  { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import axios from 'axios';
import './OtherUserHeader.css';
import { toast, ToastContainer } from 'react-toastify'; 
import 'react-toastify/dist/ReactToastify.css';

const OtherUserMenu = () => {
    const navigate = useNavigate();
    const [isFollowing, setIsFollowing] = useState(false);

    const handleLogout = () => {
        sessionStorage.removeItem("searchUserName");
        navigate('/viewpost');
    };

    const handleFollow = async (e) => {
        e.preventDefault();
    
        const loginUserName = sessionStorage.getItem("username");
        const searchUserName = sessionStorage.getItem("searchUserName");
        const formData = {
            loginUserName: loginUserName,
            searchUserName: searchUserName
        };
    
        try {
            const response = await axios.post('http://localhost:8080/socialmediaapp/following', formData, {
                headers: {
                    'Content-Type': 'application/json', 
                },
            });
            if (response.data) {
                toast.success(response.data);
                setIsFollowing(true);
            }
        } catch (error) {
            toast.error('Error occurred while following');
        }
    };
    


    return (
        <header className="header-container">
            <nav className="nav-container">
                <ul>
                    <li><Link to="/viewOtherUserPost">View Posts</Link></li>
                    <li>
                        <button onClick={handleFollow} 
                            disabled={isFollowing} 
                            className={isFollowing ? 'disabled-button' : ''}
                        >
                            {isFollowing ? 'Following' : 'Follow'}
                        </button>
                        
                    </li>
                    <li>
                        <button onClick={handleLogout}>Back</button>
                    </li>
                </ul>
            </nav>
            <ToastContainer />
        </header>
        
    );
};

export default OtherUserMenu;
