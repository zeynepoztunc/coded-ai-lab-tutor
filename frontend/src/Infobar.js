import React, { useState, useEffect } from 'react';
import './Chatbot.css';

const InfoBar = ({ navigate, universityName, courseName, labName, labInfo, timeLeft, logoUrl, loading, labId }) => {
    const [remainingTime, setRemainingTime] = useState(timeLeft);

   useEffect(() => {
    setRemainingTime(timeLeft);
    const timer = setInterval(() => {
        setRemainingTime(prevTime => Math.max(prevTime - 1, 0));
    }, 1000);

    return () => clearInterval(timer);
    }, [timeLeft]);

    const isSpecialTimeLeft = (timeLeft) => {
        return timeLeft === "Lab has not started yet!" || timeLeft === "Lab deadline passed!";
    };

     const handleInfoBarClick = () => {
        if (navigate) {
            navigate(`/labpage/${labId}`);
        }
    };




    const formatTime = (seconds) => {
        const hours = Math.floor(seconds / 3600);
        const minutes = Math.floor((seconds % 3600) / 60);
        const secs = seconds % 60;
        return [hours, minutes, secs].map(v => v < 10 ? '0' + v : v).join(':');
    };


    if (loading) {
        return (
            <div className="info-bar" onClick={handleInfoBarClick}>
                <div className="university-info">
                    <div className="university-logo-placeholder" />
                    <div>
                        <div className="university-name-placeholder placeholder" />
                        <div className="course-name-placeholder placeholder" />
                    </div>
                </div>
                <div className="lab-section">
                    <div className="lab-name-placeholder placeholder" />
                    <div className="lab-info-placeholder placeholder" />
                </div>
                <div className="time-section">
                    <div className="time-left-placeholder placeholder" />
                </div>
            </div>
        );
    }

    return (
        <div className="info-bar" onClick={handleInfoBarClick}>
            {isSpecialTimeLeft(timeLeft) ? (
                <div className="special-time-message">
                    <div className="message-content-special">
                        {timeLeft}
                    </div>
                </div>
            ) : (
                <>
                    <div className="university-info">
                        {logoUrl && <img src={logoUrl} alt="University Logo" className="university-logo"/>}
                        <div>
                            <div className="university-name">{universityName}</div>
                            <div className="course-name">{courseName}</div>
                        </div>
                    </div>
                    <div className="lab-section">
                        <div className="lab-name">{labName}</div>
                        <div className="lab-info">{labInfo}</div>
                    </div>
                    <div className="time-section">
                        <div className='time-left-info'>Time Left</div>
                        <div className="time-left">{formatTime(remainingTime)}</div>
                    </div>
                </>
            )}
        </div>
    );
};

export default InfoBar;
