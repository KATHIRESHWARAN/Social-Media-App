import React, { useState } from 'react';
import axios from 'axios';
import { useParams } from 'react-router-dom';
import { useNavigate } from 'react-router-dom';
import './AddComments.css';
import Message from '../Components/Message';

const AddComments = () => {
    const { postId } = useParams();
    const [comment, setComment] = useState('');
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState('');
    const navigate = useNavigate();

    const followingUserName = sessionStorage.getItem("followingUserName");
    const loginUserName = sessionStorage.getItem("username");

    const handleSubmit = async (e) => {
        e.preventDefault();

        const formData = {
            loginUserName : loginUserName,
            searchUserName:followingUserName,
            postId: postId,
            comment: comment,
        };

        setLoading(true);

        try {
            
            const response = await axios.post('http://localhost:8080/socialmediaapp/comment', formData, {
                headers: {
                    'Content-Type': 'application/json',  
                },
            });

            if (response.data) {
                setMessage(response.data);
                sessionStorage.removeItem("followingUserName");
                navigate(-1);
            }
        } catch (error) {
            setMessage('Error occurred while adding the comment');
        } finally {

            setLoading(false);
        }
    };

    return (
        <div className="comment-form-container">
            <h2 className='title'>Add Comments</h2>
            <form onSubmit={handleSubmit} className="comment-form">
                <label htmlFor="comment">Comment:</label>
                <textarea
                    id="comment"
                    name="comment"
                    rows="4"
                    cols="50"
                    value={comment}
                    onChange={(e) => setComment(e.target.value)}
                     className="comment-textarea"
                    required
                ></textarea>
                <br />
                <br />
                <button type="submit" className="comment-button" disabled={loading}>
                    {loading ? 'Adding...' : 'Add Comment'}
                </button>
            </form>
            <Message message={message} />
        </div>
    );
};

export default AddComments;
