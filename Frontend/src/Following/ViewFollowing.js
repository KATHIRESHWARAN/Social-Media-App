import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './ViewFollowing.css';

const ViewFollowing = () => {
    const [followingList, setFollowingList] = useState([]);
    const [error, setError] = useState(null);

    const userName =  sessionStorage.getItem("username");

    useEffect(() => {

    if (!userName) {
        setError("User not authenticated");
    
        return;
    }

        axios.get(`http://localhost:8080/socialmediaapp/following?userName=${userName}`)
            .then(response => {
                setFollowingList(response.data);
          
            })
            .catch(error => {
                setError("Error fetching following list.");
           
            });
    }, [userName]);

    return (
        <div className="following-container">
            <h2 className="following-heading">Following List:</h2>

            {error && <p className="error-message">{error}</p>} 


            {followingList.length > 0 ? (
                <>
                <div className="following-table-container">
                    <table className="following-table">
                        <thead>
                            <tr>
                                <th>Following User Name</th>
                            </tr>
                        </thead>
                        <tbody>
                            {followingList.map((following, index) => (
                                <tr key={index}>
                                    <td>{following.followingName}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
                <p className="total-followers">Total Following :  {followingList.length}</p>
                </>
            ) : (
                <h2>No Following</h2>
            )}
        </div>
    );
};

export default ViewFollowing;
