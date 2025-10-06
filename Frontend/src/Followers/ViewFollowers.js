import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './ViewFollowers.css';

const ViewFollowers = () => {
    const [followersList, setFollowersList] = useState([]);
    const [error, setError] = useState(null);

    const userName =  sessionStorage.getItem("username");

    useEffect(() => {

    if (!userName) {
        setError("User not authenticated");
    
        return;
    }

        axios.get(`http://localhost:8080/socialmediaapp/followers?userName=${userName}`)
            .then(response => {
                setFollowersList(response.data);
          
            })
            .catch(error => {
                setError("Error fetching followers list.");
           
            });
    }, [userName]);

    return (
        <div className="followers-container">
            <h2 className="followers-heading">Followers List</h2>

            {error && <p className="error-message">{error}</p>} 

        
            {followersList.length > 0 ? (
                <>
                    <div className="followers-table-container">
                        <table className="followers-table">
                            <thead>
                                <tr>
                                    <th>Followers User Name</th>
                                </tr>
                            </thead>
                            <tbody>
                                {followersList.map((follower, index) => (
                                    <tr key={index}>
                                        <td>{follower.followerName}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                    <p className="total-followers">Total Followers : {followersList.length}</p>
                </>
            ) : (
                <h2>No Followers</h2>
            )}
        </div>
    );
};

export default ViewFollowers;
