import React,{useState,useEffect} from 'react';
import logo from "./assets/img/chatbot/logo.png";
import avatar from "./assets/img/chatbot/avatar.webp";
import "./TwoFaAuthNavbar.css"

export const TwoFaAuthNavbar = ({ user_full_name, user_type}) => {
    const [logoutButtonHovered, setLogoutButtonHovered] = useState(false);

    useEffect(() => {
        applyTextGradient('headerText', ['#2B0AFF', '#C307F9']);
    }, []);

    function applyTextGradient(elementId, colors) {
        var element = document.getElementById(elementId);
        if (element) {
            element.style.background = `linear-gradient(to right, ${colors.join(', ')})`;
            element.style.webkitBackgroundClip = 'text';
            element.style.color = 'transparent';
            element.style.display = 'inline-block';
        }
    }

    const handleProfileClick = () => {
        window.location.href = '/profile';
    };

    return (

    <nav
    className="navbar navbar-expand-md fixed-top navbar-shrink py-3 navbar-light"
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
            <div className="profile-section" >
                {user_full_name && user_type ? (
                    <>
                        <div className="profile-info">
                            {avatar && <img src={avatar} alt="User Image" className="profile-pic"/>}
                            <div className="name-id-container">
                                <div className="profile-name">{user_full_name}</div>
                                <div className="profile-id">{user_type}</div>
                            </div>
                        </div>
                    </>
                ) : (
                    <div className="loading-info">Loading user details...</div>
                )}
            </div>
            <div className="collapse navbar-collapse" id="navcol-1">
                <button
                    className="btn btn-primary shadow"
                    role="button"
                    onMouseEnter={() => setLogoutButtonHovered(true)}
                    onMouseLeave={() => setLogoutButtonHovered(false)}
                    style={{
                        background: logoutButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                        color: logoutButtonHovered ? "#ffffff" : "#a50bf6",
                        boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                        borderRadius: 13,
                        borderWidth: 3,
                        borderColor: logoutButtonHovered ? "#ffffff" : "#a50bf6",
                        marginLeft: '75%',
                    }}
                >
                    Log Out
                </button>
            </div>
        </div>
    </nav>
    );
}

export default TwoFaAuthNavbar;
