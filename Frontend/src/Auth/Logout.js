import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';

const Logout = () => {
    const navigate = useNavigate();

    useEffect(() => {
      
        sessionStorage.removeItem("username");
        navigate('/');  
    }, [navigate]);

    return (
        <div>
            
        </div>
    );
};

export default Logout;
