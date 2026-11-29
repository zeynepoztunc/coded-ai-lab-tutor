import './assets/bootstrap/css/bootstrap.min.css';
import React, { useState, useEffect } from 'react';
import Footer from './Footer';
import NavBar from './NavBar';
import axios from 'axios';
import { useParams } from 'react-router-dom';

export const CoursePage = () => {
    const [course, setCourse] = useState([]);
    const [courseName, setCourseName] = useState('');
    const { courseId } = useParams(); 
    const [labs, setLabs] = useState([]);
    const [courseDetails, setCourseDetails] = useState({ courseCode: '', courseName: '' });
    const sortedLabs = labs.sort((a, b) => a.labNo - b.labNo);


    useEffect(() => {
        const fetchCourse = async () => {
            const jwtToken = localStorage.getItem('jwtToken');
    
            try {
                const response = await axios.get(`http://localhost:8080/course/${courseId}`, {
                    headers: {
                        'Authorization': `Bearer ${jwtToken}`
                    }
                });
                console.log("Fetched Courses for Student:", response.data);
                setCourse(response.data);
            } catch (error) {
                console.error('Failed to fetch course details:', error);
            }
        };
    
        fetchCourse();
    }, []);
    
    const handleLabClick = (lab) => {
        // Set the course code before navigating
        localStorage.setItem("course", lab.courseCode);

        console.log("course code");
        console.log("course code");

        // Programmatically navigate to the lab page
        // Assuming you're using React Router v6, replace this with your router's navigation method
        window.location.href = `/labpage/${lab.id}`;
    };


    useEffect(() => {
        const fetchLabs = async () => {
            const userId = localStorage.getItem('userId'); 
            const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
            console.log("course id is :", courseId);

            if (!userId) {
                console.error('Student ID is not available.');
                return;
            }
            if (!courseId) {
                console.error('Course ID is not available.');
                return;
            }
        
            try {
                const response = await axios.get(`http://localhost:8080/course/${courseId}/students/${userId}/labs`, {

                    headers: {
                        'Authorization': `Bearer ${jwtToken}`
                    }
                });
                console.log("Fetched labs for Student with course id:", response.data);
                setLabs(response.data);

            } catch (error) {
                console.error('Failed to fetch labs:', error);
            }
        };
        
        fetchLabs();
    }, []);

    return (
        <>
            <NavBar />

        { <section className="py-4 py-md-5 my-5">
            <div className="container py-md-3">
                <div className="course-page-header">
                <h2 className="display-6 fw-bold mb-3" style={{ color: "#3c76ad", textAlign: "left" }}>
                    <span id="headerText">
                    {/* <strong> {course.code} {course.name}</strong> */}
                    <strong>{course.courseName}</strong>
                    </span>                       
                </h2>
                {sortedLabs.map((lab, index) => (
                    <div key={index}>
                    <h3>
                    <a href={`/labpage/${lab.id}`} onClick={() => handleLabClick(lab)}>
                       Lab No: {lab.labNo}
                        </a>
                    </h3>
                    {/* <h6>
                        <a href={`/uploadedlab/${lab.id}`}>
                        Lab {lab.labNo} Submission Details
                        </a>
                    </h6>   */}
                    </div>
                ))}
                </div>
                <div className='course-page-message'>
                <p style={{ color: '#000000' }}></p>
                </div>
            </div>
        </section> }

{/* <section className="py-4 py-md-5 my-5">
                <div className="container py-md-3">
                    <div className="course-page-header">
                        <h2 className="display-6 fw-bold mb-3" style={{ color: "#3c76ad", textAlign: "left" }}>
                            <span id="headerText">
                                <strong>CS115 Introduction to Programming in Python</strong>
                            </span>                       
                        </h2>
                        <h3>
                            <a href="labpage">
                                    Lab 1
                            </a>
                        </h3>
                        <h6>
                            <a href="uploadedlab">
                                    Lab 1 Submission Details
                            </a>
                        </h6>  
                    </div>
                    <div className='course-page-message'>
                        <p style={{ color: '#000000' }}></p>
                    </div>
                </div>
            </section> */}

        

            <Footer />
        </>
    )
}