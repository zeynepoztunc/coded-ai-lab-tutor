import './assets/bootstrap/css/bootstrap.min.css';
import React, { useState, useEffect } from 'react';
import Footer from './Footer';
import NavBar from './NavBar';
import {useNavigate, useParams} from 'react-router-dom';
import axios from 'axios';

export const AddTestCase = () => {
    const [inputs, setInputs] = useState('');
    const [outputs, setOutputs] = useState('');
    const [answerKey, setAnswerKey] = useState('');
    const [buttonHovered, setButtonHovered] = useState(false);
    const [showModal, setShowModal] = useState(false);

    const [noOfParts, setNoOfParts] = useState('');

    const { labId } = useParams();

    useEffect(() => {
        applyTextGradient(['labText', 'submissionText'], [
            [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
            [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
        ]);
    }, []);


    const [labParts, setLabParts] = useState([]);

    const fetchLabParts = async ( labId) => {
        try {
            const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
            const response = await axios.get(`http://localhost:8080/lab_assignment/${labId}/lab_parts`, {
                headers: {
                    'Authorization': `Bearer ${jwtToken}` // Use JWT token for authorization
                }
            });
            console.log("Fetched lab parts:", response.data);
            setLabParts(response.data); // Update the lab parts state with fetched data
        } catch (error) {
            console.error('Failed to fetch lab parts:', error);
        }
    };

    useEffect(() => {
        fetchLabParts( labId);
    }, [labId]);


    const handleInputChange = (event) => {
        const { name, value } = event.target;
        if (name === 'Inputs') {
            setInputs(value);
        } else if (name === 'Outputs') {
            setOutputs(value);
        } else if (name === 'AnswerKey') {
            setAnswerKey(value);
        }
    };

    const fetchNumberOfParts = async ( labId) => {
        try {
            const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
            const response = await axios.get(`http://localhost:8080/lab_assignment/${labId}/num_parts`, {
                headers: {
                    'Authorization': `Bearer ${jwtToken}` // Use JWT token for authorization
                }
            });
            console.log("Fetched sections:", response.data);
            setNoOfParts(response.data); // Update the labs state with fetched data
        } catch (error) {
            console.error('Failed to fetch labs:', error);
        }
    };

     useEffect(() => {
         fetchNumberOfParts( labId);
     }, [labId]);

    const handleSubmit = async (event) => {
        event.preventDefault();

        const jwtToken = localStorage.getItem('jwtToken');

        try {
            const selectedPartId = event.target.elements['name-1'].value; // Get the selected lab part's ID
            console.log( "Selected Lab Part ID: ", selectedPartId);

            const response = await fetch(`http://localhost:8080/test_case?labPartId=${selectedPartId}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': 'Bearer ' + jwtToken
                },
                body: JSON.stringify({
                    input: inputs,
                    output: outputs,
                    answerKey: answerKey,
                    addedBy: "frontend",
                }),
            });

            if (!response.ok) {
                throw new Error('Failed to create test case');
            }

            // Assuming the backend responds with the created test case
            const data = await response.json();
            console.log('Created test case:', data);
            // Redirect to the landing page or any other appropriate page
            navigate(`/TestCases/${labId}`);
        } catch (error) {
            console.error('Error creating test case:', error);
            // Handle error state or display error message to the user
        }
    };




    function applyTextGradient(elementIds, colors) {
        elementIds.forEach((elementId, index) => {
            var element = document.getElementById(elementId);
            if (element) {
                element.style.background = `linear-gradient(to right, rgb(${colors[index][0]}), rgb(${colors[index][1]}), rgb(${colors[index][2]}), rgb(${colors[index][3]}), rgb(${colors[index][4]}))`;
                element.style.webkitBackgroundClip = 'text';
                element.style.color = 'transparent';
                element.style.display = 'inline-block';
            }
        });
    }

    const downloadFile = (fileName) => {
        window.location.href = `http://localhost:3000/api/files/download?fileName=${fileName}`;
    };

    const navigate = useNavigate();

    const handleTestCase = () => {
        // Redirect to the LandingPage route
        navigate('/AddTestCase');
    };



    return (
        <>
            <meta charSet="utf-8" />
            <meta
                name="viewport"
                content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
            />
            <title>Home - Brand</title>
            <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
            <link
                rel="stylesheet"
                href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
            />
            <link rel="stylesheet" href="assets/css/Drag-Drop-File-Input-Upload.css" />
            <NavBar />
            <>
                <meta charSet="utf-8" />
                <meta
                    name="viewport"
                    content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
                />
                <title>Contacts - Brand</title>
                <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
                <link
                    rel="stylesheet"
                    href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
                />

                <section className="py-5 mt-5">
                    <div className="container py-5">
                        <div className="row">
                            <div className="col-md-8 col-xl-6 text-center mx-auto">
                                <h2 className="display-6 fw-bold mb-4" />
                                <p className="text-muted">
                                    Add a new test case by providing inputs, outputs and an answer key
                                </p>
                            </div>
                        </div>
                        <div className="row d-flex justify-content-center">
                            <div className="col-md-6">
                                <div>
                                    <form className="p-3 p-xl-4" onSubmit={handleSubmit} method="post" data-bs-theme="light">
                                        <div className="mb-3">
                                            <select
                                                className="shadow form-control"
                                                id="name-1"
                                                name="Part"
                                                style={{borderRadius: '13px'}}
                                            >
                                                <option value="">Select a lab part</option>
                                                {/* Generate options for lab parts */}
                                                {labParts.map((labPart, index) => (
                                                    <option key={index + 1} value={labPart.id}>
                                                        Lab Part {labPart.partNo}
                                                    </option>
                                                ))}
                                            </select>
                                        </div>

                                        <div className="mb-3">
                                            <input
                                                className="shadow form-control"
                                                type="text"
                                                id="text-1"
                                                name="Inputs"
                                                placeholder="Inputs"
                                                value={inputs} onChange={handleInputChange}
                                                style={{borderRadius: '13px'}}
                                            />
                                        </div>
                                        <div className="mb-3">
                                            <input
                                                className="shadow form-control"
                                                type="text"
                                                id="text-2"
                                                name="Outputs"
                                                placeholder="Outputs"
                                                value={outputs} onChange={handleInputChange}
                                                style={{borderRadius: '13px'}}
                                            />
                                        </div>
                                        <div className="mb-3">
                                            <textarea
                                                className="shadow form-control"
                                                id="text-3"
                                                name="AnswerKey"
                                                rows={6}
                                                placeholder="Answer Key"
                                                value={answerKey} onChange={handleInputChange}
                                                style={{borderRadius: '13px'}}
                                            />
                                        </div>
                                        <div>
                                            <button
                                                className="btn btn-primary shadow d-block w-100"
                                                type="submit"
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
                                            >
                                                Create
                                            </button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
                <section className="py-4 py-xl-5 mb-5" />

            </>


            <Footer />
        </>
    );
};
