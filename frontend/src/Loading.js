import React, {useEffect, useRef} from 'react';
import "./Loading.css";
import loadingAnimation from './assets/img/chatbot/loading.json'
import lottie from "lottie-web";
// import { Link } from 'react-router-dom';

const Loading = () => {
    const LottieAnimation = ({ loadingAnimation }) => {
        const animationContainer = useRef(null);
        const anim = useRef(null);

        useEffect(() => {
            anim.current = lottie.loadAnimation({
                container: animationContainer.current,
                renderer: 'svg',
                loop: true,
                autoplay: true,
                animationData: loadingAnimation
            });

            return () => anim.current.destroy();
        }, [loadingAnimation]);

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
    <div className="loading-main-container">
        <div className='loading-container'>
            <LottieAnimation loadingAnimation={loadingAnimation}/>
            <div style={styles.container}>
                <h1 style={styles.header}>Page Loading</h1>
                <p style={styles.description}>The page you are looking for is currently loading. Please wait.</p>
                {/* <Link to="/" style={styles.link}>Go to Homepage</Link> */}
            </div>
        </div>
    </div>
  );
};

export default Loading;
