import { useState, useEffect } from 'react';
import axios from 'axios';
import { useParams } from 'react-router-dom';
import './ViewLikes.css';

const ViewLikes = () => {
    const { postId } = useParams();
    const [loading, setLoading] = useState(false);
    const [likes, setLikes] = useState([]);
    const [error, setError] = useState(null); 

    const userName = sessionStorage.getItem("username");

    useEffect(() => {
        if (postId && userName) {
            setLoading(true);
            setError(null);  
            axios.get(`http://localhost:8080/socialmediaapp/likes?postId=${postId}&userName=${userName}`)
                .then(response => {
                    setLikes(response.data);  
                    setLoading(false);
                })
                .catch(error => {
                    if (error.response && error.response.status === 400) {
                        setError("Invalid  Username.");
                    } else {
                        setError("There was an error fetching the Likes.");
                    }
                    setLoading(false); 
                });
        }
    }, [postId, userName]);

    return (
        <div className="view-likes-container">
            <h2 className="view-likes-heading">View Likes</h2>

            {loading && <p>Loading likes...</p>} 

            {error && <p className="error-message">{error}</p>} 

            {likes.length === 0 && !loading && !error && postId && (
                <p className="no-likes-message">No Likes found for this post.</p>  
            )}

            {likes.length > 0 && !loading && !error && (
                <>
                    <div className="likes-table-container">
                        <table className="likes-table">
                            <thead>
                                <tr>
                                    <th>Liker Name</th>
                                </tr>
                            </thead>
                            <tbody>
                                {likes.map((like, index) => (
                                    <tr key={index}>
                                        <td>{like.userName}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                    <p className="total-likes">Total Likes: {likes.length}</p>
                </>
            )}
        </div>
    );
};

export default ViewLikes;
