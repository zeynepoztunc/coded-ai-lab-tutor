import React, {useEffect, useRef} from 'react';
import "./NotFound.css";
import notFoundAnimation from './assets/img/chatbot/404.json'
import lottie from "lottie-web";
import { Link } from 'react-router-dom';

const NotFound = () => {
    const LottieAnimation = ({ notFoundAnimation }) => {
        const animationContainer = useRef(null);
        const anim = useRef(null);

        useEffect(() => {
            anim.current = lottie.loadAnimation({
                container: animationContainer.current,
                renderer: 'svg',
                loop: true,
                autoplay: true,
                animationData: notFoundAnimation
            });

            return () => anim.current.destroy();
        }, [notFoundAnimation]);

    return <div ref={animationContainer}></div>;
    };

    // Styles
const styles = {
    container: {
        textAlign: 'center',
        padding: '20px',
        fontFamily: 'Arial, circular'
    },
    header: {
        fontSize: '2rem',
        color: '#333'
    },
    description: {
        color: '#666'
    },
    link: {
        color: '#0077cc',
        textDecoration: 'none'
    }
};


  return (
    <div className="not-found-main-container">
        <div className='not-found-container'>
            <LottieAnimation notFoundAnimation={notFoundAnimation}/>
            <div style={styles.container}>
                <h1 style={styles.header}>404 - Page Not Found</h1>
                <p style={styles.description}>The page you are looking for might have been removed, had its name
                    changed, or is temporarily unavailable.</p>
                <Link to="/" style={styles.link}>Go to Homepage</Link>
            </div>
        </div>
    </div>
  );
};

export default NotFound;
