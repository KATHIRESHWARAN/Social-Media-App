
import React from 'react';
import { Link } from 'react-router-dom';
import './UserHeader.css';  // Import the corresponding CSS file

const UserHeader = () => {
    return (
        <header className="header-container">
            <nav className="nav-container">
                <ul>
                <li><Link to="/followingUserPost">Home</Link></li>
                    <li><Link to="/addpost">Add Post</Link></li>
                    <li><Link to="/viewPost">My Post</Link></li>
                    <li><Link to="/searchuser">Search</Link></li>
                    <li><Link to="/viewfollowers">View Followers</Link></li>
                    <li><Link to="/viewfollowing">View Following</Link></li>
                    <li><Link to="/logout">Logout</Link></li>
                </ul>
            </nav>
        </header>
    );
};

export default UserHeader;
