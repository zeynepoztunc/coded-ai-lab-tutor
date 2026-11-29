import './assets/bootstrap/css/bootstrap.min.css';
import React, {useState, useEffect, useRef} from 'react';
import logo from "./assets/img/chatbot/logo.png";
import Footer from './Footer';
import changePasswordData from "./assets/img/chatbot/change_password.json"
import lottie from "lottie-web";
import "./Recommendations.css"
import {useNavigate, useParams} from "react-router-dom";


export const ForgetPasswordSet = () => {
    const [buttonHovered, setButtonHovered] = useState(false);
    const [signupButtonHovered, setSignupButtonHovered] = useState(false);
    const {email} = useParams();
    const [newPassword, setNewPassword] = useState('');
    const [confirmPassword, setConfirmPassword] = useState('');
    const navigate = useNavigate();

    useEffect(() => {
        applyTextGradient('passwordText', ['#2B0AFF', '#C307F9', '#EA38C1', '#FF8CAF', '#FB8F8B']);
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

    const LottieAnimation = ({ animationData }) => {
        const animationContainer = useRef(null);
        const anim = useRef(null);

        useEffect(() => {
            anim.current = lottie.loadAnimation({
                container: animationContainer.current,
                renderer: 'svg',
                loop: true,
                autoplay: true,
                animationData: animationData
            });
            return () => anim.current.destroy();
    }, [animationData]);

        return <div ref={animationContainer}></div>;
    };

    const handleChangePassword = async (e) => {
    e.preventDefault();
    console.log(newPassword);

    if (newPassword !== confirmPassword) {
        alert('Passwords do not match!');
        return;
    }
    try {
        const response = await fetch(`http://localhost:8001/passwords/ChangePassword?email=${encodeURIComponent(email)}&password=${encodeURIComponent(newPassword)}`, {
            method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },

}       );
        if (response.ok) {
            console.log('Password changed successfully');
            navigate('/login');
        } else {
            console.error('Failed to change password');
            alert('Failed to change password');
        }
    } catch (error) {
        console.error('Error changing password:', error);
        alert('Error changing password');
    }
};

    return (
        <>
            <meta charSet="utf-8" />
            <meta
                name="viewport"
                content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
            />
            <title>Forgotten Password - Brand</title>
            <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
            <link
                rel="stylesheet"
                href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
            />
            <nav
                className="navbar navbar-expand-md fixed-top navbar-shrink py-3 navbar-light"
                id="mainNav"
                style={{
                    background: "#ffffff",
                    color: "#0077ff",
                    boxShadow: "0px 0px 13px 2px #bec1de"
                }}
            >
                <div className="container" >
                    <img
                        src= {logo}
                        width={51}
                        height={51}
                        style={{ paddingRight: 0, marginRight: 6 }}
                    />
                    <a className="navbar-brand d-flex align-items-center" href="/">
                        <span style={{ color: "#1d0042", borderColor: "#FFF5E4" }}>CODED.</span>
                    </a>
                    <button
                        data-bs-toggle="collapse"
                        className="navbar-toggler"
                        data-bs-target="#navcol-1"
                    >
                        <span className="visually-hidden">Toggle navigation</span>
                        <span className="navbar-toggler-icon" />
                    </button>
                    <div className="collapse navbar-collapse" id="navcol-1">
                        <ul className="navbar-nav mx-auto">
                            <li className="nav-item">
                                <a
                                    className="nav-link"
                                    href="/"
                                    style={{ color: "#1d0042" }}
                                >
                                    Home
                                </a>
                            </li>
                            <li className="nav-item" />

                        </ul>
                        <a
                            className="btn btn-primary shadow"
                            role="button"
                            onMouseEnter={() => setSignupButtonHovered(true)}
                            onMouseLeave={() => setSignupButtonHovered(false)}
                            style={{
                                background: signupButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                                color: signupButtonHovered ? "#ffffff" : "#a50bf6",
                                boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                borderRadius: 13,
                                borderWidth: 3,
                                borderColor: signupButtonHovered ? "#ffffff" : "#a50bf6"
                            }}
                            href="Signup"
                        >
                            Signup
                        </a>
                    </div>
                </div>
            </nav>
            <section className="py-4 py-md-5 mt-5" style={{ background: "#ffffff" }}>
                <div className="container py-md-5">
                    <div className="row d-flex align-items-center">
                        <div className="col-md-6 text-center">
                            <div className="lottie-container-otp">
                                <LottieAnimation animationData={changePasswordData}/>
                            </div>
                        </div>
                        <div className="col-md-5 col-xl-4 text-center text-md-start">
                            <h2 className="display-6 fw-bold mb-4" style={{color: "#3c76ad"}}>
                                Set your new{" "}
                                <span id="passwordText" style={{color: "#3c76ad"}}>
                                    Password.
                                </span>
                            </h2>
                            <p className="text-muted">
                                Set a new password for your account associated with <strong>{email}</strong>.
                            </p>
                            <form method="post" data-bs-theme="light" onSubmit={handleChangePassword}>
                                <div className="mb-3">
                                    <input
                                        className="shadow form-control"
                                        type="Password"
                                        name="new-password"
                                        placeholder="New Password"
                                        style={{borderRadius: 11}}
                                         value={newPassword}
                                        onChange={(e) => setNewPassword(e.target.value)}
                                    />
                                </div>
                                <div className="mb-3">
                                    <input
                                        className="shadow form-control"
                                        type="Password"
                                        name="new-password-again"
                                        placeholder="New password again"
                                        style={{borderRadius: 11}}
                                         value={confirmPassword}
                                         onChange={(e) => setConfirmPassword(e.target.value)}
                                    />
                                </div>
                                <div className="mb-5">
                                    <button
                                        className="btn btn-primary shadow"
                                        role="button"
                                        onMouseEnter={() => setButtonHovered(true)}
                                        onMouseLeave={() => setButtonHovered(false)}
                                        style={{
                                            background: buttonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                                            color: buttonHovered ? "#ffffff" : "#a50bf6",
                                            boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                            borderRadius: 13,
                                            borderWidth: 3,
                                            borderColor: buttonHovered ? "var(--bs-navbar-active-color)" : "#a50bf6"
                                        }}
                                    >
                                        Set Password
                                    </button>

                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </section>
            <Footer/>
        </>

    );
}

export default ForgetPasswordSet;