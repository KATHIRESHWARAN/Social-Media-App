import { useState, useEffect } from 'react';
import axios from 'axios';
import { format } from 'date-fns';
import { useParams } from 'react-router-dom';
import './ViewComments.css';

const ViewComments = () => {    
    const { postId } = useParams();
    const [loading, setLoading] = useState(false);
    const [comments, setComments] = useState([]);
    const [error, setError] = useState(null);  // To store any error messages

    const userName = sessionStorage.getItem("username");

    useEffect(() => {
        if (postId && userName) {
            setLoading(true);
            setError(null);  
            axios.get(`http://localhost:8080/socialmediaapp/comment?postId=${postId}&userName=${userName}`)
                .then(response => {
                    setComments(response.data); 
                    setLoading(false);
                })
                .catch(error => {
                    if (error.response && error.response.status === 400) {
                        setError("Invalid Post ID or Username.");
                    } else {
                        
                        setError("There was an error fetching the comments.");
                    }
                    setLoading(false); 
                });
        }
    }, [postId, userName]);

    const formatDate = (dateTime) => {
        const { year, month, day } = dateTime.date;
        const { hour, minute, second } = dateTime.time;
        const jsDate = new Date(year, month - 1, day, hour, minute, second);
        
        if (isNaN(jsDate)) {
            console.error("Invalid Date:", dateTime);
            return "Invalid Date"; 
        }
        
        const formattedDate = format(jsDate, 'yyyy-MM-dd HH:mm:ss');
        return formattedDate;
    };

    return (
        <div className="comments-container">
            <h2>View Comments</h2>

            {loading && <p>Loading comments...</p>}

            {error && <p className="error-message">{error}</p>} 

            {comments.length === 0 && !loading && !error && postId && (
                <p>No comments found for this post.</p>
            )}

            {comments.length > 0 && !loading && !error && (
                <>
                    <table className="comments-table">
                        <thead>
                            <tr>
                                <th>User Name</th>
                                <th>Comment</th>
                                <th>Created At</th>
                            </tr>
                        </thead>
                        <tbody>
                            {comments.map((comment, index) => (
                                <tr key={index}>
                                    <td>{comment.commenterName}</td>
                                    <td>{comment.comment}</td>
                                    <td>{formatDate(comment.commentCreatedAt)}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                    <p className="comments-count">Total Comments: {comments.length}</p>
                </>
            )}
        </div>
    );
};

export default ViewComments;
