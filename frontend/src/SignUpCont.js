import './assets/bootstrap/css/bootstrap.min.css';
import logo from "./assets/img/chatbot/logo.png";
import Footer from './Footer';
import React, { useState, useEffect } from 'react';
import { useLocation } from 'react-router-dom';

export const SignUpCont = () => {
    const [buttonHovered, setButtonHovered] = useState(false);
    const [accountButtonHovered, setAccountButtonHovered] = useState(false);

    useEffect(() => {
        applyTextGradient('fewThingsText', ['#2B0AFF', '#C307F9', '#EA38C1', '#FF8CAF', '#FB8F8B']);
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

    const location = useLocation();
    const queryParams = new URLSearchParams(location.search);
    const email = queryParams.get('email');
    const password = queryParams.get('password');

    const [university, setUniversity] = useState('');
    const [schoolId, setSchoolId] = useState('');
    const [department, setDepartment] = useState('');

    const handleCreateAccount = async (e) => {
        e.preventDefault();

        const user = {
            email: email,  // Add email from the first page
            password: password,  // Add password from the first page
            university: e.target.elements.university.value,
            schoolId: e.target.elements.school_id.value,
            department: e.target.elements.department.value,
        };

        console.log('User:', user);
    
        try {
            const response = await fetch('http://localhost:3000/api/users/register', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(user),
            });
    
            if (response.ok) {
                console.log('User registered successfully');
                // Redirect or handle success accordingly
                window.location.replace("/");
            } else {
                console.error('Registration failed');
            }
        } catch (error) {
            console.error('Error during registration:', error);
        }
    };

    return (
        <>
            <meta charSet="utf-8" />
            <meta
                name="viewport"
                content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
            />
            <title>Sign up - Brand</title>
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
                        src={logo}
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
                                    className="nav-link active"
                                    href="/"
                                    style={{ color: "#1d0042" }}
                                >
                                    Home
                                </a>
                            </li>
                            <li className="nav-item">
                                <a
                                    className="nav-link"
                                    href="#features"
                                    style={{ color: "#1d0042" }}
                                >
                                    Features
                                </a>
                            </li>
                            <li className="nav-item" />
                            <li className="nav-item">
                                <a
                                    className="nav-link"
                                    href="contacts.html"
                                    style={{ color: "#1d0042" }}
                                >
                                    Contacts
                                </a>
                            </li>
                            <li className="nav-item">
                                <a
                                    className="nav-link"
                                    href="ForgatPassword"
                                    style={{ color: "#1d0042" }}
                                >
                                    Forgotten Password
                                </a>
                            </li>
                        </ul>
                        <a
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
                                borderColor: buttonHovered ? "#ffffff" : "#a50bf6"
                            }}
                            href="Login"
                        >
                            Login
                        </a>
                    </div>
                </div>
            </nav>
            <section className="py-4 py-md-5 my-5 text-center">
                <div className="container py-md-5">
                    <div className="row">
                        <div className="col-md-6 col-lg-8 col-xl-6 offset-lg-3 text-md-start mx-auto">
                            <h2 className="display-6 fw-bold mb-5">
                                Just a&nbsp;
                                <span id='fewThingsText'>
                                    <strong>Few Things&nbsp;</strong>
                                </span>
                                More
                            </h2>
                            <form onSubmit={handleCreateAccount} data-bs-theme="light">
                                <div className="mb-3">
                                    <input
                                        className="w-100 shadow-sm form-control"
                                        type="text"
                                        name="university"
                                        placeholder="University Name"
                                        style={{ borderRadius: 13 }}
                                    />
                                </div>
                                <div className="mb-3">
                                    <input
                                        className="w-100 shadow-sm form-control"
                                        type="text"
                                        name="school_id"
                                        placeholder="School ID"
                                        style={{ borderRadius: 13 }}
                                    />
                                </div>
                                <div className="mb-3">
                                    <input
                                        className="w-100 shadow-sm form-control"
                                        type="text"
                                        name="department"
                                        placeholder="Department"
                                        style={{ borderRadius: 13 }}
                                    />
                                </div>
                                <div className="mb-5">
                                    <button
                                        type='submit'
                                        className="btn btn-primary shadow"
                                        role="button"
                                        onMouseEnter={() => setAccountButtonHovered(true)}
                                        onMouseLeave={() => setAccountButtonHovered(false)}
                                        style={{
                                            background: accountButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1, #FB8F8B)` : "#ffffff",
                                            color: accountButtonHovered ? "#ffffff" : "#a50bf6",
                                            boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                            borderRadius: 13,
                                            borderWidth: 3,
                                            borderColor: accountButtonHovered ? "var(--bs-navbar-active-color)" : "#a50bf6"
                                        }}>
                                        Create account
                                    </button>
                                </div>
                            </form>
                            <p className="text-muted">
                                Have an account?{" "}
                                <a href="login">
                                    Log in&nbsp;
                                    <svg
                                        xmlns="http://www.w3.org/2000/svg"
                                        width="1em"
                                        height="1em"
                                        viewBox="0 0 24 24"
                                        strokeWidth={2}
                                        stroke="currentColor"
                                        fill="none"
                                        strokeLinecap="round"
                                        strokeLinejoin="round"
                                        className="icon icon-tabler icon-tabler-arrow-narrow-right"
                                    >
                                    </svg>
                                </a>
                                &nbsp;
                            </p>
                        </div>
                    </div>
                </div >
            </section >


            <Footer />
        </>
    );
}

export default SignUpCont;