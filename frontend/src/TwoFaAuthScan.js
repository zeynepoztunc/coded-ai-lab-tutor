import React, {useState, useRef, useEffect} from 'react';
import TwoFaAuthNavbar from "./TwoFaAuthNavbar";
import "./TwoFaAuthScan.css";
import success_gif from "./assets/img/chatbot/2fa_success.gif"
import fail_gif from "./assets/img/chatbot/2fa_fail.gif"
import verify_gif from "./assets/img/chatbot/verify.gif"
import {useParams} from "react-router-dom";

const TwoFaAuthScan = () => {
  const [statusMessage, setStatusMessage] = useState('');
  const [totp_code, setCode] = useState(new Array(6).fill(''));
  const inputs = useRef([]);
  const [email, setEmail] = useState();
  const {userID} = useParams()
  const [userType, setUserType] = useState();
  const [userFullName, setUserFullName] = useState();
  const [isVerifying, setIsVerifying] = useState(false);


  useEffect(() => {
    const fetchUserEmail = async () => {
      console.log("Fetching user email for user ID:", userID);
      try {
        const response = await fetch(`http://localhost:8004/user/${userID}/getEmailAddress`, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json'
          }
        });
        const data = await response.json();
        if (response.ok) {
          setEmail(data.email);
        } else {
          console.error('Failed to fetch email:');
        }
      } catch (error) {
        console.error('Network error when trying to fetch email:', error);
      }
    };

    const fetchUserType = async () => {
      console.log("Fetching user type  for user ID:", userID);
      try {
        const response = await fetch(`http://localhost:8004/user/${userID}/getUserType`, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json'
          }
        });
        const data = await response.json();
        if (response.ok) {
          setUserType(data.user_type);
        } else {
          console.error('Failed to fetch user Type:');
        }
      } catch (error) {
        console.error('Network error when trying to fetch user type:', error);
      }
    };

    const fetchUserFullName = async () => {
      console.log("Fetching user Full Name  for user ID:", userID);
      try {
        const response = await fetch(`http://localhost:8004/user/${userID}/getUserFullName`, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json'
          }
        });
        const data = await response.json();
        if (response.ok) {
          setUserFullName(data.full_name);
        } else {
          console.error('Failed to fetch user full name:');
        }
      } catch (error) {
        console.error('Network error when trying to fetch user full name:', error);
      }
    }

    if (userID) {
      fetchUserEmail();
      fetchUserType();
      fetchUserFullName();
    }
  }, [userID]);

  const handleChange = (value, index) => {
    const newCode = [...totp_code];
    newCode[index] = value;
    setCode(newCode);
    if (index < 5 && value) {
      inputs.current[index + 1].focus();
    }
  };

  const handlePaste = (e) => {
    e.preventDefault();
    const pasteData = e.clipboardData.getData('text').slice(0, 6).split('');
    if (pasteData.length === 6) {
      setCode(pasteData);
      inputs.current[5].focus();
    }
  };

  const verifyCode = async () => {
      setIsVerifying(true);
      const fullCode = totp_code.join('');
      console.log("Verifying code:", fullCode, "for email:", email);
    try {
      const response = await fetch('http://localhost:8004/verify-2fa', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
         body: JSON.stringify({ email: email, totp_code: fullCode })
      });
      const data = await response.json();
      setIsVerifying(false);
      if (response.ok) {
        setStatusMessage('Code verified successfully!');
        setIsVerifying(false);
        setTimeout(() => {
        window.location.href = `/InstructorDashboard`;
      }, 2000);
      } else {
        setStatusMessage(data.message || 'Failed to verify code. Try again.');
        setIsVerifying(false);
      }
    } catch (error) {
      setIsVerifying(false);
      setStatusMessage('Network error when trying to verify code.');
    }
  };
  const renderStatus = () => {
    if (isVerifying) {
      return <div className="status-container">
        <img src={verify_gif} alt="Verifying"/>
        <p>Verifying...</p>
      </div>
    } else if (statusMessage.includes('success')) {
      return (
        <>
          <div className="status-container">
          <img src={success_gif} alt="Success" />
          <p>{statusMessage}</p>
          </div>
        </>
      );
    } else if (statusMessage) {
      return (
        <>
          <div className="status-container">
          <img src={fail_gif} alt="Fail" />
          <p>{statusMessage}</p>
          </div>
        </>
      );
    }
  };

  return (
    <div className="two-fa-main-container">
      <TwoFaAuthNavbar user_full_name={userFullName} user_type={userType}/>
      <div className='two-fa-container'>
        <div className="two-fa-form">
          <h2>Two Factor Authentication</h2>
          <div className='two-fa-description'>
            <p>
              Open your Google Authenticator app and enter the 6-digit verification code associated
              with <span className="two-fa-important">{email}</span>.
              This code ensures that only you can access your account and refreshes every 30 seconds.
            </p>
            <p>
              Make sure to <span className="two-fa-important">enter the code before it expires</span>. If your code does
              expire, <span className="two-fa-important">wait for a new code</span> from your
              Google Authenticator app and enter it here.
            </p>

          </div>
          <div className="inputs-container" onPaste={handlePaste}>
            {totp_code.map((digit, idx) => (
                <input
                    key={idx}
                    type="text"
                    inputMode="numeric"
                    maxLength="1"
                    autoComplete="off"
                    className="two-fa-input"
                    value={digit}
                    onChange={(e) => handleChange(e.target.value, idx)}
                    ref={(ref) => inputs.current[idx] = ref}
                    aria-label={`Character ${idx + 1}`}
                />
            ))}
          </div>
          <button onClick={verifyCode} className="two-fa-button">
            Verify Code
          </button>
          {renderStatus()}
        </div>
      </div>
    </div>
  );
};

export default TwoFaAuthScan;
