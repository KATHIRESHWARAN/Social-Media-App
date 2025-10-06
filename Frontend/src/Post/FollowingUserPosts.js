import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { format } from 'date-fns';
import { useNavigate } from 'react-router-dom';
import './FollowingUserPosts.css';
import { toast, ToastContainer } from 'react-toastify'; // Import toast and ToastContainer
import 'react-toastify/dist/ReactToastify.css';

const FollowingUserPosts = () => {
   
    const [posts, setPosts] = useState([]);
    const [loading, setLoading] = useState(true);
    const userName = sessionStorage.getItem("username");
    const userRole = "followingUser";
    const navigate = useNavigate();

    const loginUserName = sessionStorage.getItem("username");

    useEffect(() => {
        axios.get(`http://localhost:8080/socialmediaapp/post?userRole=${userRole}&userName=${userName}`) 
            .then(response => {
                setPosts(response.data);  
                setLoading(false); 
            })
            .catch(error => {
                console.error("There was an error fetching the posts!", error);
                setLoading(false);
            });
    }, [userName]);  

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

    const handleAddComment = (postId,userName) => {
        sessionStorage.setItem("followingUserName",userName);
        const postIdString = String(postId);
        navigate(`/followerAddComments/${postIdString}`);
    };

    const handleAddLikes = async (postId, userName) => {
        const postIdString = String(postId);      
        const formData = {
            loginUserName: loginUserName,
            searchUserName: userName,
            postId: postIdString,
        };

        setLoading(true);

        try {
            
            const response = await axios.post('http://localhost:8080/socialmediaapp/likes', formData, {
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (response.data) {
                toast.success(response.data);
            }
        } catch (error) {
            toast.error('Error occurred while adding the Likes');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div>
        <h2>All Posts</h2>

        {loading ? (
            <p>Loading posts...</p>
        ) : (
            <div className="posts-container">
            {posts.length > 0 ? (
                posts.map(post => (
                    <div key={post.postId} className="post-card">
                        
                        <div className="post-content">
                            <div className="post-info">
                                <p><strong>UserName:</strong> {post.userName}</p>
                            </div>
                            <div className="post-info">
                                <p><strong>Post:</strong> {post.content}</p>
                            </div>
                            <div className="post-meta">
                                <p><strong>Created At:</strong> {formatDate(post.postCreatedAt)}</p>
                                <p><strong>Comments Count:</strong> {post.commentCount}</p>
                                <p><strong>Likes Count:</strong> {post.likesCount}</p>
                            </div>
                        </div>
                        <div className="post-actions">
                            <button className="comment-btn" onClick={() => handleAddComment(post.postId, post.userName)}>Add Comment</button>
                            <button className="like-btn" onClick={() => handleAddLikes(post.postId, post.userName)}>Add Like</button>
                        </div>
                    </div>
                ))
            ) : (
                <p className="no-post">No posts available</p>
            )}
        </div>
        )}
        <ToastContainer />
    </div>
    );
};

export default FollowingUserPosts;
