import React, { useState } from 'react';
import axios from 'axios';
import './AddPost.css';
import { useNavigate } from 'react-router-dom';
import Message from '../Components/Message';

const AddPost = () => {
    const [content, setContent] = useState('');
    const [errorMessage, setErrorMessage] = useState('');
    const [successMessage, setSuccessMessage] = useState('');
    const [isSubmitting, setIsSubmitting] = useState(false);
    const [message, setMessage] = useState('');
    const navigate = useNavigate();

    const userName = sessionStorage.getItem("username");

    const handleContentChange = (event) => {
        setContent(event.target.value);
    };

    const handleSubmit = async (event) => {
        event.preventDefault();
        setIsSubmitting(true); 

        if (!content.trim()) {
            setErrorMessage('Content cannot be empty.');
            return;
        }
        setErrorMessage('');
        setSuccessMessage('');

        const formData = {
            userName:userName,
            content:content
        };

            
        await axios.post('http://localhost:8080/socialmediaapp/post',formData, {
            headers: {
                'Content-Type': 'application/json'
                },
            })
            .then((response) => {
                if (response.data) {
                  navigate(-1);
                }
              })
              .catch((error) => {
                console.error('Error:', error);
                setMessage('An error occurred. Please try again later.');
            });
    };

    return (
        <div className="post-form-container">
            <h2>Create Post</h2>
                <form onSubmit={handleSubmit} className="post-form">
                    <label htmlFor="content">Content:</label><br />
                    <textarea
                        id="content"
                        name="content"
                        rows="4"
                        cols="50"
                        required
                        value={content}
                        onChange={handleContentChange}
                        className="post-textarea"
                        disabled={isSubmitting}
                    ></textarea>
                    <br /><br />
                    {errorMessage && <p style={{ color: 'red' }}>{errorMessage}</p>}
                    {successMessage && <p style={{ color: 'green' }}>{successMessage}</p>}
                    <button type="submit" className="post-button" disabled={isSubmitting}> {isSubmitting ? 'Added' : 'Post'} </button>
            </form>
            <Message message={message} />
        </div>
        
    );
};

export default AddPost;
