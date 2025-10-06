import React from 'react';
import './HomePage.css';
import Header from './Header/Header';
import img1 from './assets/img1.jpg';
import img2 from './assets/img2.jpg';
import img3 from './assets/img3.jpg';
import img4 from './assets/img4.jpg';

const HomePage = () => {
    return (
        <div>
            <Header/>
            <div className="home-container">
                <div className="header">
                    <h1>SOCIAL MEDIA APP</h1>
                </div>

                <div className="image-container">
                    <div className="image-item">
                        <img src={img1} alt="Image-1" />
                    </div>
                    <div className="image-item">
                        <img src={img2} alt="Image-2" />
                    </div>
                    <div className="image-item">
                        <img src={img3} alt="Image-3" />
                    </div>
                    <div className="image-item">
                        <img src={img4} alt="Image-4" />
                    </div>
                </div>
            </div>
        </div>
    );
};

export default HomePage; 
