import React, { useEffect, useRef, useState } from 'react';
import "./Chatbot.css";

const WelcomeMessage = ({ user }) => {
  const textWrapperRef = useRef(null);
  const [name, setName] = useState("");
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const fetchUserDetails = async () => {
      try {
        setLoading(true);
        const response = await fetch(`http://localhost:8000/user/${user}/details`);
        if (!response.ok) {
          throw new Error('Failed to fetch messages');
        }
        const data = await response.json();
        setName(data.name);

      } catch (error) {
        console.error('Error fetching messages:', error);
      }
      setLoading(false);
    };

    fetchUserDetails();
  }, [user]);

  useEffect(() => {
    const textWrapper = textWrapperRef.current;
    const line = textWrapper.querySelector('.line');
    const letters = textWrapper.querySelectorAll('.letter');

    line.style.opacity = '0';
    line.animate([
      { transform: 'scaleY(0)' },
      { transform: 'scaleY(1)' }
    ], {
      duration: 600,
      fill: 'forwards'
    });

    letters.forEach((letter, index) => {
      letter.animate([
        { opacity: 0, transform: 'translateY(-20px)' },
        { opacity: 1, transform: 'translateY(0px)' }
      ], {
        delay: 500 + index * 60,
        duration: 600,
        fill: 'forwards'
      });
    });
  }, [loading]);

  const welcomeMessage = `Welcome ${name}, how can I help you today?`;
  const words = welcomeMessage.split(' ');

  return (
    <h1 className="ml11">
      <span className="text-wrapper" ref={textWrapperRef}>
        <span className="line line1"></span>
         {!loading ? (
          words.map((word, index) => (
            <React.Fragment key={index}>
              <span className={`letter ${word === name ? 'name' : ''}`}>{word}</span>
              {index < words.length - 1 && ' '}
            </React.Fragment>
          ))
        ) : (
          <span></span>
        )}
      </span>
    </h1>
  );
};

export default WelcomeMessage;
