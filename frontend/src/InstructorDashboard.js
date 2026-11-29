import './assets/bootstrap/css/bootstrap.min.css';
import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import Footer from './Footer';
import NavBar from './NavBar';
import axios from 'axios';
import Loading from "./Loading";

export const InstructorDashboard = () => {
    const [enrollButtonHovered, setEnrollButtonHovered] = useState(false);
    const [initialBorderStyle, setInitialBorderStyle] = useState('1px solid rgba(0, 0, 0, 0.125)');
    const path = useNavigate();
    const [hasPreviousLab] = useState(false);
    const [courses, setCourses] = useState([]);
    const navigate = useNavigate();
    const [isLoading, setIsLoading] = useState(true);



    useEffect(() => {
        const fetchCourses = async () => {
            const userId = localStorage.getItem('userId'); 
            const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
    
            if (!userId) {
                console.error('Instructor ID is not available.');
                return;
            }
        
            try {
                const response = await axios.get(`http://localhost:8080/course/instructor/${userId}`, {
                    headers: {
                        'Authorization': `Bearer ${jwtToken}`
                    }
                });
                console.log("Fetched Courses:", response.data);
                setCourses(response.data);
                setIsLoading(false);

            } catch (error) {
                console.error('Failed to fetch courses:', error);
            }
        };
        
        fetchCourses();
    }, []);
    
    const handleCourseClick = (courseId) => {
        navigate(`/ViewUploadedLabs/${courseId}`); // Navigate to ViewUploadedLabs with courseId
      }

    useEffect(() => {
        applyTextGradient('headerText1', ['#2B0AFF', '#C307F9']);
        applyTextGradient('headerText2', ['#2B0AFF', '#C307F9']);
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

    const renderAnalytics = () => {
        if (hasPreviousLab) {
            return (
                <div>
                    {/* Render your pie chart or graph for previous lab analytics */}
                    {/* Example with a placeholder */}
                    <p>This is where your pie chart or graph will be displayed</p>
                </div>
            );
        } else {
            return (
                <div>
                    <p>No previous lab analytics available.</p>
                </div>
            );
        }
    };

    if (isLoading) {
        return <Loading />;
    } else {
        return (
            <>
                <meta charSet="utf-8" />
                <meta
                    name="viewport"
                    content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
                />
                <title>CODED | Dashboard</title>
                <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
                <link
                    rel="stylesheet"
                    href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
                />

                <NavBar  activeSection='dashboard' />

                {/* <section className="py-4 py-md-5 my-5">
                    <div className="container py-md-3">
                        <div className="all-courses-header">
                            <h2 className="display-6 fw-bold mb-3" style={{ color: "#3c76ad", textAlign: "left" }}>
                                <span id="headerText1">
                                    <strong>Analytics of the Last Lab</strong>
                                </span>
                            </h2>
                        </div>
                    </div>

                    <div className="container py-md-3">
                        <div className="row justify-content-center align-items-center">
                            <div className="col-md-4" key="lab-average">
                                <div
                                    className="card shadow-sm"
                                    style={{
                                        borderRadius: '13px',
                                        width: '100%',
                                        height: '10rem',
                                        display: 'flex',
                                        justifyContent: 'center',
                                        alignItems: 'center',
                                        }}>
                                    <h4 className='card-title'>
                                        <strong>Average Grade</strong>
                                    </h4>
                                    <h5 className="card-value">89.4/100</h5>
                                </div>
                            </div>
                            <div className="col-md-4" key="lab-stddiv">
                                <div
                                    className="card shadow-sm"
                                    style={{
                                        borderRadius: '13px',
                                        width: '100%',
                                        height: '10rem',
                                        display: 'flex',
                                        justifyContent: 'center',
                                        alignItems: 'center',
                                        }}>
                                    <h4 className='card-title'>
                                        <strong>Standard Diviation</strong>
                                    </h4>
                                    <h5 className="card-value">5.2</h5>
                                </div>
                            </div>
                            <div className="col-md-4" key="lab-top-questions">
                                <div
                                    className="card shadow-sm"
                                    style={{
                                        borderRadius: '13px',
                                        width: '100%',
                                        height: '10rem',
                                        display: 'flex',
                                        justifyContent: 'center',
                                        alignItems: 'center',
                                        }}>
                                    <h4 className='card-title'>
                                        <strong>Top 3 Questions</strong>
                                    </h4>
                                    <h5 className="card-value">1. What is an array?</h5>
                                    <h5 className="card-value">2. What is a for loop?</h5>
                                    <h5 className="card-value">3. What is an if statement?</h5>
                                </div>
                            </div>
                        </div>
                    </div>

                </section> */}

                <section className="py-4 my-5">
                    <div className="container py-md-3">
                        <div className="all-courses-header">
                            <h2 className="display-6 fw-bold mb-3" style={{ color: "#3c76ad", textAlign: "left" }}>
                                <span id="headerText">
                                    <strong>Courses</strong>
                                </span>
                            </h2>
                        </div>

                        <div className="container py-md-3">
                        <div className="row justify-content-center align-items-center">
                        {courses.length > 0 ? (
            courses.map((course, index) => (
                <div className="col-md-4" key={index}>
                        <div
                            className="card shadow-sm"
                            onClick={() => handleCourseClick(course.id)}
                            style={{
                                borderRadius: '13px',
                                marginBottom: '1rem',
                                width: '100%',
                                height: '10rem',
                                display: 'flex',
                                justifyContent: 'center',
                                alignItems: 'center',
                                cursor: 'pointer',
                                position: 'relative',
                                overflow: 'hidden',
                                transition: 'border 0.3s ease',
                                border: initialBorderStyle, // Ensure initialBorderStyle is defined
                                boxShadow: '0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px'
                            }}
                            onMouseOver={(e) => {
                                e.currentTarget.style.borderColor = '#c307f9';
                                e.currentTarget.style.borderRadius = '13px';
                            }}
                            onMouseOut={(e) => {
                                e.currentTarget.style.border = initialBorderStyle; // Ensure initialBorderStyle is defined
                            }}
                        >
                            <div className="card-body text-center">
                                <h4 className='card-code'>
                                    <strong>{course.courseCode}</strong>
                                </h4>
                                <h5 className="card-title">{course.courseName}</h5>
                                {/* additional details */}
                            </div>
                        </div>
                </div>
            ))
        ) : (
            <div className="col-md-4">
            <div
                className="card shadow-sm"
                style={{
                    borderRadius: '13px',
                    marginBottom: '1rem',
                    width: '100%',
                    height: '10rem',
                    display: 'flex',
                    justifyContent: 'center',
                    alignItems: 'center',
                    cursor: 'pointer',
                    position: 'relative',
                    overflow: 'hidden',
                    transition: 'border 0.3s ease',
                    border: 'initialBorderStyle', // Ensure initialBorderStyle is defined
                    boxShadow: '0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px',
                    textAlign: 'center', // Ensures text is centered
                }}
            >
                <div>No courses available.</div>
            </div>
        </div>
    )}


                            <div className="col-md-4">
                                <div
                                    className="card shadow-sm"
                                    style={{
                                        borderRadius: '13px',
                                        marginBottom: '1rem',
                                        width: '100%',
                                        height: '10rem',
                                        display: 'flex',
                                        justifyContent: 'center',
                                        alignItems: 'center',
                                        }}>
                                    <button
                                        className="btn btn-primary shadow"
                                        role="button"
                                        onMouseEnter={() => setEnrollButtonHovered(true)}
                                        onMouseLeave={() => setEnrollButtonHovered(false)}
                                        onClick={(e) => path('/addCourse')}
                                        style={{
                                            background: enrollButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                                            color: enrollButtonHovered ? "#ffffff" : "#a50bf6",
                                            boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                            borderRadius: 13,
                                            borderWidth: 3,
                                            borderColor: enrollButtonHovered ? "#ffffff" : "#a50bf6",
                                            width: '150px'
                                        }}
                                    >
                                        Create a New Course
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </section>
            <Footer />
            </>
        )
    }
}