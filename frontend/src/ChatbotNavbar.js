import React,{useState,useEffect} from 'react';
import logo from "./assets/img/chatbot/logo.png";
import universityLogo from "./assets/img/chatbot/universities/bilkent_logo.png";
import pp from "./assets/img/chatbot/profile-photo-keeper.png"
import Infobar from "./Infobar";
import "./Chatbot.css";
import { useNavigate } from 'react-router-dom';
import { QuestionCircleOutlined} from '@ant-design/icons';


export const ChatbotNavbar = ({ activeSection, user_id, lab_id}) => {
     const [labDetails, setLabDetails] = useState(null);
     const [userDetails, setUserDetails] = useState(null);
     const [isLoading, setIsLoading] = useState(false);



     useEffect(() => {
        applyTextGradient('headerText', ['#2B0AFF', '#C307F9']);
        if (user_id) {
            fetchUserDetails()
        }
        if (lab_id) {
            fetchLabDetails();

        }
    }, [lab_id, user_id]);


    function applyTextGradient(elementId, colors) {
        var element = document.getElementById(elementId);
        if (element) {
            element.style.background = `linear-gradient(to right, ${colors.join(', ')})`;
            element.style.webkitBackgroundClip = 'text';
            element.style.color = 'transparent';
            element.style.display = 'inline-block';
        }
    }

    const fetchLabDetails = async () => {
        setIsLoading(true);
        try {
            const response = await fetch(`http://localhost:8000/labs/${lab_id}/details`);
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const data = await response.json();
            setLabDetails(data);
        } catch (error) {
            console.error('Failed to fetch lab details:', error);
        } finally {
            setIsLoading(false);
        }
    };

    const fetchUserDetails = async () => {
        if (!user_id) {
            console.log('User ID is not provided');
            return;
        }
        setIsLoading(true);
        try {
            const response = await fetch(`http://localhost:8000/user/${user_id}/details`)
            if (!response.ok)
            {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const data = await response.json();
            setUserDetails(data);
        } catch (error) {
             console.error('Failed to fetch user details:', error);
        } finally {
            setIsLoading(false);
        }
    };


    const goToProfile = () => {
        window.location.href = '/profile';
    };


    const navigate = useNavigate();



    return (

    <nav
    className="navbar navbar-expand-md fixed-top navbar-shrink py-2 navbar-light"
    id="mainNav"
    style={{
        background: "#ffffff",
        color: "#0077ff",
        boxShadow: "0px 0px 13px 2px #bec1de"
    }}
>
        <div className="container">
            <img
                src={logo}
                width={51}
                height={51}
                style={{paddingRight: 0, marginRight: 6}}
            />
            <a className="navbar-brand d-flex align-items-center" href="/">
                <span style={{color: "#1d0042", borderColor: "#FFF5E4"}}>CODED.</span>
            </a>
            <button
                data-bs-toggle="collapse"
                className="navbar-toggler"
                data-bs-target="#navcol-1"
            >
                <span className="visually-hidden">Toggle navigation</span>
                <span className="navbar-toggler-icon"/>
            </button>
            <div className="collapse navbar-collapse" id="navcol-1">
                {lab_id !== 'undefined' && <Infobar
                    universityName={labDetails ? labDetails.university_name : ''}
                    courseName={labDetails ? labDetails.course_code : ''}
                    labName={labDetails ? `Lab ${labDetails.lab_no}` : ''}
                    labInfo={labDetails ? labDetails.objective : ''}
                    timeLeft={labDetails ? labDetails.time_left : 0}
                    logoUrl={labDetails ? universityLogo : null}
                    loading={!labDetails}
                    navigate={navigate}
                    labId = {lab_id}
                />}
                <div className="profile-section" onClick={goToProfile}>
                    {userDetails ? (
                        <>
                            <div className="profile-info">
                                {pp && <img src={pp} alt="User Image" className="profile-pic"/>}
                                <div className="name-id-container">
                                    <div className="profile-name">{userDetails.full_name}</div>
                                    <div className="profile-id">{userDetails.school_id}</div>
                                </div>
                            </div>
                        </>
                    ) : (
                        <div className="loading-info">Loading user details...</div>
                    )}
                </div>
                <div className="info-button"
                     onClick={() => window.open('https://coded-inc.gitbook.io/documentation-students/feature-guides/chatbot', '_blank')}>
                    <QuestionCircleOutlined/>
                </div>
            </div>
        </div>
    </nav>
    );
}

export default ChatbotNavbar;
