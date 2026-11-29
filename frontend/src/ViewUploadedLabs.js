import React, { useState, useEffect } from "react";
import NavBar from "./NavBar";
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import { jwtDecode } from 'jwt-decode';
import { useParams } from 'react-router-dom';
import { format, parseISO } from 'date-fns';
import Loading from "./Loading";


const ViewUploadedLabs = () => {
  const [labs, setLabs] = useState([]);
  const { courseId } = useParams();
  const [isLoading, setIsLoading] = useState(true);
  const [viewButtonHovered, setViewButtonHovered] = useState({});
  const sortedLabs = labs.sort((a, b) => a.labNo - b.labNo);


  // Function to handle hover event for a specific button
  const handleButtonHover = (labId) => {
    setViewButtonHovered((prevState) => ({
      ...prevState,
      [labId]: true,
    }));
  };

  // Function to handle leaving hover event for a specific button
  const handleButtonLeave = (labId) => {
    setViewButtonHovered((prevState) => ({
      ...prevState,
      [labId]: false,
    }));
  };


    function formatDate(dateString) {
    if (!dateString) return ' - '; // Check if the date string is null or undefined and return a placeholder

    const date = parseISO(dateString); // Parses the date string into a Date object
    return format(date, "EEEE, d MMMM yyyy, hh:mm aa"); // Formats the date
  }

  useEffect(() => {
    applyTextGradient('assignText', ['#2B0AFF', '#C307F9', '#EA38C1', '#FF8CAF', '#FB8F8B']);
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
   // Define the fetchLabs function inside the component if it uses setLabs
   const fetchLabs = async (courseId) => {
    try {
      const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
      const response = await axios.get(`http://localhost:8080/course/${courseId}/lab_assignment1`, {
        headers: {
          'Authorization': `Bearer ${jwtToken}` // Use JWT token for authorization
        }
      });
      console.log("Fetched labs:", response.data);
      setLabs(response.data); // Update the labs state with fetched data
      setIsLoading(false);
    } catch (error) {
      console.error('Failed to fetch labs:', error);
    }
  };

  // Use useEffect to call fetchLabs when the component mounts or courseId changes
  useEffect(() => {
    fetchLabs(courseId);
  }, [courseId]); 

  // Adjust your course click handler to fetch labs
  const handleCourseClick = (courseId) => {
    fetchLabs(courseId);
  };

  const navigate = useNavigate();

  const handleLab = (labId) => {
    // Redirect to the LandingPage route
    navigate(`/LabPageInst/${labId}`);
  };

    const handleNewLabClick = (courseId) => {
        navigate(`/createNewLab/${courseId}`); // Navigate to createNewLab with courseId
    }


    const handleSimilarity = () => {
    // Redirect to the LandingPage route
    navigate('/uploadforsimilarity');
  };

  const handleNewLab = () => {
    // Redirect to the LandingPage route
    navigate('/createnewlab');
  };

  //const [logoutButtonHovered, setLogoutButtonHovered] = useState(false);
  const [viewButtonHovered2, setViewButtonHovered2] = useState(false);
  const [createButtonHovered, setCreateButtonHovered] = useState(false);
  const [similarityButtonHovered, setSimilarityButtonHovered] = useState(false);

    if (isLoading) {
        return <Loading />;
    } else {
        return (
            <>
                <meta charSet="utf-8"/>
                <meta
                    name="viewport"
                    content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
                />
                <title>FAQ - Brand</title>
                <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css"/>
                <link
                    rel="stylesheet"
                    href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
                />
                <NavBar></NavBar>
                <section className="py-5 my-5">
                    <div className="container">
                        <div className="row">
                            <div className="col">
                                <div className="d-flex justify-content-end">
                                    <div>
                                        <button
                                            type="button"
                                            className="btn btn-primary btn-sm shadow"
                                            role="button"
                                            onMouseEnter={() => setCreateButtonHovered(true)}
                                            onMouseLeave={() => setCreateButtonHovered(false)}
                                            style={{
                                                background: createButtonHovered
                                                    ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                                                    : "#ffffff",
                                                color: createButtonHovered ? "#ffffff" : "#a50bf6",
                                                boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                                borderRadius: 13,
                                                borderWidth: 3,
                                                borderColor: createButtonHovered ? "#ffffff" : "#a50bf6",
                                                marginRight: '10px' // Added spacing between buttons
                                            }}
                                            onClick={() => handleNewLabClick(courseId)}
                                        >
                                            Create New Lab Assignment
                                        </button>
                                        <button
                                            type="button"
                                            className="btn btn-primary btn-sm shadow"
                                            role="button"
                                            onMouseEnter={() => setSimilarityButtonHovered(true)}
                                            onMouseLeave={() => setSimilarityButtonHovered(false)}
                                            style={{
                                                background: similarityButtonHovered
                                                    ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                                                    : "#ffffff",
                                                color: similarityButtonHovered ? "#ffffff" : "#a50bf6",
                                                boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                                borderRadius: 13,
                                                borderWidth: 3,
                                                borderColor: similarityButtonHovered ? "#ffffff" : "#a50bf6",
                                            }}
                                            onClick={handleSimilarity}
                                        >
                                            Upload Files for Similarity Check
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div className="container py-5">
                        <div className="row mb-2">
                            <div className="col-md-8 col-xl-6 text-center mx-auto">

                                <h2 className="display-6 fw-bold mb-5">
                                    All Published&nbsp;
                                    <span id='headerText'>
                                      <strong>Assignments</strong>
                                    </span>
                                </h2>
                            </div>
                        </div>
                        <div>
                            <div className="row mb-2">
                                {/* Header Row */}
                                <div className="col-md-3"><h3>Assignment</h3></div>
                                <div className="col-md-3"><h3>Published</h3></div>
                                <div className="col-md-3"><a className="fs-4"></a></div>
                                <div className="col-md-3"><h3>View Details</h3></div>

                            </div>
                            <hr/>

                            {sortedLabs.map((lab) => (
                              <div className="row mb-2" key={lab.id}>
                                {/* Assignment Details */}
                                <div className="col-md-3"><a className="fs-4">Lab {lab.labNo}</a></div>
                                <div className="col-md-3"><a className="fs-4">{formatDate(lab.publishTime)}</a></div>
                                <div className="col-md-3"><a className="fs-4"></a></div>

                                <div className="col-md-3">
                                  <button
                                    type="button"
                                    className="btn btn-primary shadow"
                                    onMouseEnter={() => handleButtonHover(lab.id)}
                                    onMouseLeave={() => handleButtonLeave(lab.id)}
                                    style={{
                                      background: viewButtonHovered[lab.id] ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                                      color: viewButtonHovered[lab.id] ? "#ffffff" : "#a50bf6",
                                      boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                      borderRadius: 13,
                                      borderWidth: 3,
                                      borderColor: viewButtonHovered[lab.id] ? "#ffffff" : "#a50bf6",
                                      width: "150px",
                                      marginRight: "2em",
                                    }}
                                    onClick={() => handleLab(lab.id)}
                                  >
                                    View Assignment
                                  </button>
                                </div>
                              </div>
                            ))}

                        </div>


                    </div>

                </section>
            </>
        );
    }
};

export default ViewUploadedLabs;
