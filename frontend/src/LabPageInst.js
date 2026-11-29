import "./assets/bootstrap/css/bootstrap.min.css";
import React, { useState, useEffect } from "react";
import Footer from "./Footer";
import NavBar from "./NavBar";
import { useNavigate, useParams } from "react-router-dom";
import axios from "axios";
import { format, parseISO } from "date-fns";
import { Input, notification } from "antd";
import Modal from "react-modal";
import Loading from "./Loading";

export const LabPageInst = () => {
  const [OKbuttonHovered, setOKButtonHovered] = useState(false);
  const [testButtonHovered, setTestButtonHovered] = useState(false);
  const [gradeButtonHovered, setGradeButtonHovered] = useState(false);
  const [cancelButtonHovered, setCancelButtonHovered] = useState(false);
  const [hoveredButtonIndex, setHoveredButtonIndex] = useState(null);
  const [hoveredAnalysisButtonIndex, setHoveredAnalysisButtonIndex] = useState(null);


  const navigate = useNavigate();

  const { labId } = useParams();
  const [lab, setLab] = useState([]);
  const [uploadedLabs, setUploadedLabs] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [feedback, setFeedback] = useState(null);
  const [grade, setGrade] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [key, setKey] = useState("");

  const [isLoading, setIsLoading] = useState(true);

  const handleFeedbackChange = (e) => {
    const value = e.target.value;
    setFeedback(value);
  };

  const handleGradeChange = (event) => {
    setGrade(event.target.value);
    if (event.target.value < 0) {
      setErrorMessage("Grade cannot be below 0");
    } else {
      setErrorMessage("");
    }
  };

  const openModal = () => {
    setIsModalOpen(true);
  };

  const closeModal = () => {
    setIsModalOpen(false);
  };

  const handleOk = async (labId) => {
    // Accept the labId as a parameter
    const jwtToken = localStorage.getItem("jwtToken");
    const userId = localStorage.getItem("userId");

    if (!jwtToken) {
      console.error("JWT token is missing.");
      return;
    }

    // Prepare data as JSON object including the ID
    const data = {
      id: labId, // Use the labId passed as a parameter
      grade: grade,
      feedback: feedback,
      graded_by_id: userId,
    };

    // Define headers for the request
    const headers = {
      Authorization: `Bearer ${jwtToken}`,
      "Content-Type": "application/json",
    };

    axios
      .put("http://localhost:8080/uploadedLab", data, { headers: headers })
      .then((response) => {
        console.log("Grade and feedback given successfully:", response.data);
      })
      .catch((error) => {
        console.error("Error during the grade giving processing:", error);
        if (error.response) {
          // The request was made and the server responded with a status code
          // that falls out of the range of 2xx
          console.error("Error data:", error.response.data);
          console.error("Error status:", error.response.status);
          console.error("Error headers:", error.response.headers);
        } else if (error.request) {
          // The request was made but no response was received
          console.error("No response received:", error.request);
        } else {
          // Something happened in setting up the request that triggered an Error
          console.error("Error message:", error.message);
        }
      });
      

    setIsModalOpen(false);
  };

  const handleCancel = () => {
    setIsModalOpen(false);
  };

  const handleDownloadFile = (uploadKey, filename) => {
    const jwtToken = localStorage.getItem('jwtToken');
    console.log('Upload key is', uploadKey);
    if (!uploadKey || !jwtToken) {
        console.error('Upload key or JWT token is missing.');
        return;
    }
    // Build the query parameter URL
    const url = `http://localhost:8080/api/downloadtolocal?key=${encodeURIComponent(uploadKey)}`;
    axios.get(url, {
        headers: {
            'Authorization': `Bearer ${jwtToken}`
        },
        responseType: 'blob' // Assuming you want to handle a file download
    })
    .then((response) => {
        console.log('File retrieved successfully:', response.data);
        // Create a download link and click it to download the file
        const url = window.URL.createObjectURL(new Blob([response.data]));
        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', filename); // Use the provided filename
        document.body.appendChild(link);
        link.click();
    })
    .catch((error) => {
        console.error('Error retrieving file:', error);
    });
};



  const handleDownloadLabFile = () => {
    const jwtToken = localStorage.getItem("jwtToken");
    const uploadKeyForFile = lab.uploadKey; // Make sure this is correctly pulling from your state
    console.log("Upload key is", uploadKeyForFile);

    if (!uploadKeyForFile || !jwtToken) {
      console.error("Upload key or JWT token is missing.");
      return;
    }

    // Build the query parameter URL
    const url = `http://localhost:8080/api/downloadtolocal?key=${encodeURIComponent(
      uploadKeyForFile
    )}`;

    axios
      .get(url, {
        headers: {
          Authorization: `Bearer ${jwtToken}`,
        },
        responseType: "blob", // Assuming you want to handle a file download
      })
      .then((response) => {
        console.log("File retrieved successfully:", response.data);
        // Create a download link and click it to download the file
        const url = window.URL.createObjectURL(new Blob([response.data]));
        const link = document.createElement("a");
        link.href = url;
        link.setAttribute("download", lab.fileName); //to be changed
        document.body.appendChild(link);
        link.click();
      })
      .catch((error) => {
        console.error("Error retrieving file:", error);
      });
  };

  function formatDate(dateString) {
    if (!dateString) return " - "; // Check if the date string is null or undefined and return a placeholder

    const date = parseISO(dateString); // Parses the date string into a Date object
    return format(date, "EEEE, d MMMM yyyy, hh:mm aa"); // Formats the date
  }
  useEffect(() => {
    const fetchLab = async () => {
      const userId = localStorage.getItem("userId");
      const jwtToken = localStorage.getItem("jwtToken"); // Retrieve the stored JWT token

      if (!userId) {
        console.error("Student ID is not available.");
        return;
      }

      try {
        const response = await axios.get(
          `http://localhost:8080/lab_assignment/${labId}`,
          {
            headers: {
              Authorization: `Bearer ${jwtToken}`,
            },
          }
        );
        console.log("Fetched Lab for Student:", response.data);
        setLab(response.data);
        //setFileId(response.data.file_id); // Use setState function to update fileId
        console.log("file id is: ", response.data.file_id);
      } catch (error) {
        console.error("Failed to fetch labs:", error);
      }
    };

    fetchLab();
  }, []);

  useEffect(() => {
    const fetchUploadedLabs = async () => {
      const userId = localStorage.getItem("userId");
      const jwtToken = localStorage.getItem("jwtToken"); // Retrieve the stored JWT token

      if (!userId) {
        console.error("Student ID is not available.");
        return;
      }

      try {
        const response = await axios.get(
          `http://localhost:8080/lab_assignment/${labId}/uploaded-labs`,
          {
            headers: {
              Authorization: `Bearer ${jwtToken}`,
            },
          }
        );
        console.log("All Fetched Uploaded Labs:", response.data);
        setIsLoading(false);
        setUploadedLabs(response.data);
        localStorage.setItem("labId", response.data[0].id);
        //localStorage.setItem("key", response.data.uploadKey);
        console.log("The school id: ");
        console.log(response.data[0].studentId);

        localStorage.setItem("schoolId", response.data[0].studentId);

        //setFileId(response.data.file_id); // Use setState function to update fileId
        console.log("file id is: ", response.data.file_id);
      } catch (error) {
        console.error("Failed to fetch uploaded labs:", error);
      }
    };

    fetchUploadedLabs();
  }, []);

  const handleTestButtonClick = () => {
    // allstudentstestcase/${courseId}/${labId} olacak
    navigate("/allstudentstestcase/2/10"); // BURASI BACKE BAĞLANINCA DEĞİŞSİNNN
  };
  const codeInspectHandler = (theKey) => {
    console.log("the key before sending ", key);
    localStorage.setItem("key", theKey);
    navigate("/CodeInspection");
  };

  
  const handleTestCaseClick = () => {
    // Redirect to the LandingPage route
    navigate(`/TestCases/${labId}`);
  };

  useEffect(() => {
    applyTextGradient(
      ["labText", "submissionText"],
      [
        [
          [43, 10, 255],
          [195, 7, 249],
          [234, 56, 193],
          [255, 140, 175],
          [251, 143, 139],
        ],
        [
          [43, 10, 255],
          [195, 7, 249],
          [234, 56, 193],
          [255, 140, 175],
          [251, 143, 139],
        ],
      ]
    );
  }, []);

  function applyTextGradient(elementIds, colors) {
    elementIds.forEach((elementId, index) => {
      var element = document.getElementById(elementId);
      if (element) {
        element.style.background = `linear-gradient(to right, rgb(${colors[index][0]}), rgb(${colors[index][1]}), rgb(${colors[index][2]}), rgb(${colors[index][3]}), rgb(${colors[index][4]}))`;
        element.style.webkitBackgroundClip = "text";
        element.style.color = "transparent";
        element.style.display = "inline-block";
      }
    });
  }

  const downloadFile = (fileName) => {
    window.location.href = `http://localhost:3000/api/files/download?fileName=${fileName}`;
  };

  if (isLoading) {
    return <Loading />;
  } else {
    return (
        <>
          <>
            <meta charSet="utf-8"/>
            <meta
                name="viewport"
                content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
            />
            <title>Home - Brand</title>
            <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css"/>
            <link
                rel="stylesheet"
                href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
            />
            <link
                rel="stylesheet"
                href="assets/css/Drag-Drop-File-Input-Upload.css"
            />
            <NavBar></NavBar>
            <header className="pt-5">
              <div className="container pt-4 pt-xl-5">
                <div className="row pt-5">
                  <div className="col-md-8 text-center text-md-start mx-auto">
                    <div className="text-center">
                      <h1 className="display-4 fw-bold mb-5">
                        <span id="headerText">Lab {lab.labNo}:&nbsp;</span>
                        {lab.objective}
                      </h1>
                      <div className="container">
                        <table className="table table-hover table-custom">
                          <thead className="thead-light">
                          <tr>
                            <th>Item</th>
                            <th>Date</th>
                            <th>Status</th>
                          </tr>
                          </thead>
                          <tbody>
                          <tr>
                            <td>Uploaded</td>
                            <td>{formatDate(lab.publishTime)}</td>
                            <td>-</td>
                          </tr>
                          <tr>
                            {/* <td>Due</td>
                                              <td>{formatDate(lab.deadline)}</td>
                                              <td>-</td> */}
                          </tr>
                          <tr>
                            <td>Late Submission</td>
                            <td>Not applicable</td>
                            <td>
                              {lab.lateSubmission ? "Allowed" : "Not Allowed"}
                            </td>
                          </tr>
                          </tbody>
                        </table>
                      </div>

                      {/* <p className="fs-5 text-muted mb-5" style={{ fontSize: 15 }}>
                                          Due Date: 10/10/2023&nbsp; &nbsp; 12:30
                                      </p> */}
                    </div>
                    <p className="fs-5 text-muted mb-5" style={{fontSize: 15}}>
                      &nbsp;&nbsp;
                    </p>
                    <div
                        className="table-responsive text-start"
                        style={{
                          boxShadow: "0px 0px 14px 2px #bec1de",
                          borderRadius: "13px",
                        }}
                    >
                      <table className="table table-striped-columns table-hover">
                        <thead>
                        <tr>
                          <th>Assignment File</th>
                        </tr>
                        </thead>
                        <tbody>
                        <tr>
                          <td
                              onClick={handleDownloadLabFile}
                              style={{
                                textDecoration: "underline",
                                cursor: "pointer",
                              }}
                          >
                            {lab.fileName}
                          </td>
                          {/* <td>
                                                      <a href="http://localhost:3000/api/files/download?fileName=CS223_Project__V1.0.pdf" data-view="true">
                                                          View
                                                      </a>
                                                  </td> */}
                          {/* <td data-view="true">
                                                      <a href="http://localhost:3000/api/files/download?fileName=CS223_Project__V1.0.pdf" download>
                                                          Download
                                                      </a>
                                                  </td> */}
                          <td>
                            <a href="" onClick={handleTestCaseClick}>
                              Test Cases
                            </a>
                          </td>
                        </tr>
                        </tbody>
                      </table>
                    </div>
                    <div className="text-center position-relative"/>
                  </div>
                </div>
              </div>
            </header>
            <div className="container d-flex justify-content-center align-items-center">
              {/* Centered container for file upload */}
              <div className="row pt-5">
                {/* <div className="col-md-8 text-center text-md-start mx-auto">
                              <div className="files color form-group mb-3">
                                  <input type="file" multiple="" name="files" />
                              </div>
                              <div className="text-center">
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
                                          marginBottom: 40,
                                          marginTop: 15,
                                          borderColor: buttonHovered ? "var(--bs-navbar-active-color)" : "#a50bf6"
                                      }}
                                  >
                                      Upload New Lab File
                                  </button>
                              </div>
                          </div> */}
              </div>
            </div>
            <header>
              <div className="container pt-4 pt-xl-5">
                <hr/>
                <div className="row pt-5">
                  <div className="col-md-8 col-lg-9 text-center text-md-start mx-auto">
                    <div className="text-center">
                      <h1
                          className="display-4 fw-bold mb-5"
                          style={{fontSize: 30}}
                          id="submissionText"
                      >
                        All Lab Submissions
                      </h1>
                    </div>
                    <div
                        className="text-center "
                        style={{
                          boxShadow: "0px 0px 14px 2px #bec1de",
                          borderRadius: "13px",
                          marginBottom: 50,
                        }}
                    >
                      <table className="table table-striped-columns table-hover">
                        <thead>
                        <tr>
                          <th className="text-center">Student Name</th>
                          <th className="text-center">ID</th>
                          {/* <th className="text-center">Section No</th> */}
                          <th className="text-center">Submitted Files</th>
                          <th className="text-center">Submission Time</th>
                          <th className="text-center">Grade</th>
                          <th className="text-center"></th>
                          <th className="text-center">Code Inspection</th>
                        </tr>
                        </thead>
                        <tbody>
                        {uploadedLabs.map((lab, index) => (
                            <tr key={index}>
                              <td>{lab.studentFullName}</td>
                              <td>{lab.schoolId} </td>
                              {/* <td>{lab.sectionNumber}</td> */}
                              <td
                                onClick={() => handleDownloadFile(lab.uploadKey,lab.sourceCodeName)} // Pass lab.uploadKey as an argument
                                style={{
                                    textDecoration: "underline",
                                    cursor: "pointer",
                                }}
                            >
                                {lab.sourceCodeName}
                            </td>
                            <td>{formatDate(lab.submissionDate)}</td>
                              <th className="text-center">
                                {lab.grade !== -1 ? lab.grade : "Not Graded"}
                              </th>
                              <td>
                                {/* <button
                                                          className="btn btn-primary shadow"
                                                          onMouseEnter={() => setGradeButtonHovered(true)}
                                                          onMouseLeave={() => setGradeButtonHovered(false)}
                                                          style={{
                                                              background: gradeButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                                                              color: gradeButtonHovered ? "#ffffff" : "#a50bf6",
                                                              boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                                              borderRadius: 13,
                                                              borderWidth: 3,
                                                              borderColor: gradeButtonHovered ? "var(--bs-navbar-active-color)" : "#a50bf6"
                                                          }}
                                                      >
                                                          Grade
                                                      </button> */}

                                <label
                                    className="form-label"
                                    htmlFor="email"
                                    style={{
                                      color: "#C307F9",
                                      fontFamily: 'Raleway, "Helvetica"',
                                      fontSize: "14px",
                                      fontWeight: "bold",
                                      marginLeft: "1px",
                                      paddingLeft: "0px",
                                      paddingBottom: "-10px",
                                      textDecoration: "underline",
                                    }}
                                >
                                  <button
                                      className="btn btn-primary shadow"
                                      onMouseEnter={() => setHoveredButtonIndex(index)}
                                      onMouseLeave={() => setHoveredButtonIndex(null)}
                                      onClick={openModal}
                                      style={{
                                        background: hoveredButtonIndex === index ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",

                                        color: hoveredButtonIndex === index ? "#ffffff" : "#a50bf6",

                                        boxShadow:
                                            "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                        borderRadius: 13,
                                        borderWidth: 3,
                                        borderColor: hoveredButtonIndex === index ? "var(--bs-navbar-active-color)" : "#a50bf6",

                                      }}
                                  >
                                    {" "}
                                    Grade
                                  </button>
                                  <Modal
                                      title={<>Give Grade</>}
                                      isOpen={isModalOpen}
                                      onRequestClose={closeModal}
                                      contentLabel="Example Modal"
                                      style={{
                                        borderRadius: 13,
                                        borderWidth: 3,
                                        borderColor: gradeButtonHovered
                                            ? "var(--bs-navbar-active-color)"
                                            : "#a50bf6",
                                        overlay: {
                                          backgroundColor: "rgba(0, 0, 0, 0.5)",
                                        },
                                        content: {
                                          width: "50%",
                                          height: "50%", // Adjust the width of the modal as needed
                                          maxWidth: "600px",
                                          margin: "auto",
                                          borderRadius: "8px",
                                          padding: "20px",
                                          overflow: "hidden", // Prevent scrolling
                                        },
                                      }}
                                      // onOk={handleOk}
                                      // onCancel={handleCancel}
                                      footer={[
                                        <button key="back" onClick={handleCancel}>
                                          Cancel
                                        </button>,
                                        <button
                                            key="submit"
                                            type="primary"
                                            onClick={handleOk}
                                        >
                                          Give Grade
                                        </button>,
                                      ]}
                                  >
                                    <section
                                        style={{
                                          background: "#ffffff",
                                          marginBottom: "10vh",
                                        }}
                                    >
                                      <div className="container py-md-3">
                                        <div align="center">
                                          <h4
                                              id="lab-name-header"
                                              style={{
                                                marginBottom: "1vh",
                                                color: "#1d0042",
                                              }}
                                          >
                                            <strong>
                                              Enter Your Grade and Give Feedback
                                            </strong>
                                          </h4>
                                          <h4
                                              id="lab-name-header"
                                              style={{
                                                marginBottom: "1vh",
                                                color: "#1d0042",
                                              }}
                                          >
                                            <strong>&nbsp;</strong>
                                          </h4>

                                          <h4
                                              id="lab-name-header"
                                              style={{
                                                marginBottom: "1vh",
                                                color: "#1d0042",
                                              }}
                                          >
                                            <strong>Enter Your Grade</strong>
                                          </h4>
                                          <form method="post" data-bs-theme="light">
                                            <div className="mb-3">
                                              <input
                                                  className="shadow form-control"
                                                  type="number"
                                                  name="labName"
                                                  style={{
                                                    borderRadius: 13,
                                                    width: "300px",
                                                  }}
                                                  value={grade}
                                                  onChange={handleGradeChange}
                                                  required
                                              />
                                              {errorMessage && (
                                                  <p style={{color: "red"}}>
                                                    {errorMessage}
                                                  </p>
                                              )}
                                            </div>
                                          </form>
                                        </div>
                                        <h4
                                            id="lab-name-header"
                                            style={{
                                              marginBottom: "1vh",
                                              color: "#1d0042",
                                            }}
                                        >
                                          <strong>&nbsp;</strong>
                                        </h4>
                                        <div align="center">
                                          <h4
                                              id="lab-name-header"
                                              style={{
                                                marginBottom: "1vh",
                                                color: "#1d0042",
                                              }}
                                          >
                                            <strong>Enter Your Feedback</strong>
                                          </h4>
                                          <form method="post" data-bs-theme="light">
                                            <div className="mb-3">
                                              <input
                                                  className="shadow form-control"
                                                  type="feedback"
                                                  name="feedback"
                                                  style={{borderRadius: 13}}
                                                  //required
                                                  value={feedback}
                                                  onChange={handleFeedbackChange}
                                              />
                                            </div>
                                          </form>
                                        </div>

                                        <div align="center">
                                          <button
                                              className="btn btn-primary shadow"
                                              role="button"
                                              onMouseEnter={() =>
                                                  setCancelButtonHovered(true)
                                              }
                                              onMouseLeave={() =>
                                                  setCancelButtonHovered(false)
                                              }
                                              onClick={closeModal}
                                              style={{
                                                background: cancelButtonHovered
                                                    ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                                                    : "#ffffff",
                                                color: cancelButtonHovered
                                                    ? "#ffffff"
                                                    : "#a50bf6",
                                                boxShadow:
                                                    "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                                borderRadius: 13,
                                                borderWidth: 3,
                                                borderColor: cancelButtonHovered
                                                    ? "#ffffff"
                                                    : "#a50bf6",
                                                width: "150px",
                                                marginRight: "2em",
                                              }}
                                          >
                                            Cancel
                                          </button>
                                          <button
                                              className="btn btn-primary shadow"
                                              role="button"
                                              onMouseEnter={() =>
                                                  setOKButtonHovered(true)
                                              }
                                              onMouseLeave={() =>
                                                  setOKButtonHovered(false)
                                              }
                                              onClick={() => handleOk(lab.id)} // Pass lab.id to handleOk
                                              style={{
                                                background: OKbuttonHovered
                                                    ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                                                    : "#ffffff",
                                                color: OKbuttonHovered
                                                    ? "#ffffff"
                                                    : "#a50bf6",
                                                boxShadow:
                                                    "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                                borderRadius: 13,
                                                borderWidth: 3,
                                                borderColor: OKbuttonHovered
                                                    ? "#ffffff"
                                                    : "#a50bf6",
                                                width: "150px",
                                              }}
                                          >
                                            OK
                                          </button>
                                        </div>
                                      </div>
                                    </section>
                                  </Modal>
                                </label>
                              </td>
                              <td>
                                <button
                                    className="btn btn-primary shadow"
                                    onMouseEnter={() => setHoveredAnalysisButtonIndex(index)}
                                    onMouseLeave={() => setHoveredAnalysisButtonIndex(null)}
                                    onClick={() => {
                                      setKey(lab.uploadKey);
                                      codeInspectHandler(lab.uploadKey);
                                      console.log("the key inside onlcik before sending ", lab.uploadKey);
                                  }}          
                                    style={{
                                        background: hoveredAnalysisButtonIndex === index ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",

                                        color: hoveredAnalysisButtonIndex === index ? "#ffffff" : "#a50bf6",

                                        boxShadow:
                                            "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                                        borderRadius: 13,
                                        borderWidth: 3,
                                        borderColor: hoveredAnalysisButtonIndex === index ? "var(--bs-navbar-active-color)" : "#a50bf6",
                                    }}
                                >
                                  Inspect Student Code
                                </button>
                              </td>
                            </tr>
                        ))}
                        </tbody>
                      </table>
                    </div>
                    <div className="text-center position-relative"/>
                  </div>
                </div>
              </div>
              <div className="text-center">
                <button
                    className="btn btn-primary shadow"
                    role="button"
                    onMouseEnter={() => setTestButtonHovered(true)}
                    onMouseLeave={() => setTestButtonHovered(false)}
                    onClick={() => handleTestButtonClick()}
                    style={{
                      background: testButtonHovered
                          ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                          : "#ffffff",
                      color: testButtonHovered ? "#ffffff" : "#a50bf6",
                      boxShadow:
                          "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                      borderRadius: 13,
                      borderWidth: 3,
                      marginBottom: 40,
                      marginTop: 15,
                      borderColor: testButtonHovered
                          ? "var(--bs-navbar-active-color)"
                          : "#a50bf6",
                    }}
                >
                  View Test Case Results
                </button>
              </div>
            </header>
          </>

          <Footer/>
        </>
    );
  }
};
