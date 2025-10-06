
import React from 'react';
import './Message.css'; 

const Message = ({ message }) => {
    if (!message) return null; // Don't render anything if there's no message

    return (
        <div className="message">
            {message}
        </div>
    );
};

export default Message;
