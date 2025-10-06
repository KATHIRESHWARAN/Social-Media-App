import React from 'react';
import { Link } from 'react-router-dom'; 
import './Header.css'; 

const Header = () => {
    return (
        <header className="app-header">
            <div className="header-content">
                <nav>
                    <Link to="/" className="nav-link">Home</Link>
                    <Link to="/createAccount" className="nav-link">Create Account</Link>
                    <Link to="/login" className="nav-link">Login</Link>
                </nav>
            </div>
        </header>
    );
};

export default Header;
