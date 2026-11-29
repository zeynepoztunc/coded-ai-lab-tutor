import "./assets/bootstrap/css/bootstrap.min.css";
import React, { useState, useEffect } from "react";
import "./profile.css";
import NavBar from "./NavBar";
import Footer from "./Footer";
import "./UploadedLab.css";
export const UploadedLab = () => {
  const [changeProfileButtonHovered, setChangeProfileButtonHovered] =
    useState(false);
  const [logoutButtonHovered, setLogoutButtonHovered] = useState(false);
  const [isDarkMode, setDarkMode] = useState(false);
  const [downloadButtonHovered, setDownloadButtonHovered] = useState(false);

  useEffect(() => {
    applyTextGradient("headerText", ["#2B0AFF", "#C307F9"]);
  }, []);
  const toggleSwitch = () => {
    setDarkMode(!isDarkMode);
  };
  function applyTextGradient(elementId, colors) {
    var element = document.getElementById(elementId);
    if (element) {
      element.style.background = `linear-gradient(to right, ${colors.join(
        ", "
      )})`;
      element.style.webkitBackgroundClip = "text";
      element.style.color = "transparent";
      element.style.display = "inline-block";
    }
  }
  const handleFileDownload = () => {};

  const [buttonHovered, setButtonHovered] = useState(false);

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

  const containerStyles = {
    backgroundColor: isDarkMode ? "#121212" : "#FFFFFF", // #FFFFFF is just an example for light mode
    color: isDarkMode ? "#FFFFFF" : "#000000", // You might want to change the text color as well
    transition: "background-color 0.3s ease", // Smooth transition for color change
    // ... any other styles you want to apply globally
  };

  return (
    <>
      <meta charSet="utf-8" />
      <meta
        name="viewport"
        content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
      />
      <title>Code Analysis Results</title>
      <link rel="stylesheet" href="assets/bootstrap/css/bootstrap.min.css" />
      <link
        rel="stylesheet"
        href="https://fonts.googleapis.com/css?family=Raleway:300italic,400italic,600italic,700italic,800italic,400,300,600,700,800&display=swap"
      />
      <link
        rel="stylesheet"
        href="assets/css/Drag-Drop-File-Input-Upload.css"
      />
      <div style={containerStyles}>
        {" "}
        <NavBar />
        <section className="py-5 mt-5">
          <div className="container py-5">
            <div className="row">
              <div className="col-md-8 col-xl-6 text-center mx-auto">
                <h2 className="display-6 fw-bold mb-4">
                  CS 125 - Introduction to Data Analysis for Social Sciences{" "}
                </h2>
              </div>
            </div>
            <div className="col-md-8 col-xl-6 text-center mx-auto">
              <h2 className="display-6 fw-bold mb-4" />
              Lab2_Strings_Section3_10Oct.pdf&nbsp; &nbsp; &nbsp;{" "}
              <button
                className="btn btn-primary shadow"
                role="button"
                onMouseEnter={() => setDownloadButtonHovered(true)}
                onMouseLeave={() => setDownloadButtonHovered(false)}
                style={{
                  background: downloadButtonHovered
                    ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                    : "#ffffff",
                  color: downloadButtonHovered ? "#ffffff" : "#a50bf6",
                  boxShadow:
                    "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                  borderRadius: 13,
                  borderWidth: 3,
                  borderColor: downloadButtonHovered ? "#ffffff" : "#a50bf6",
                }}
                onClick={handleFileDownload}
              >
                Download
              </button>
              <div />
            </div>
            <body id="page-top">
              <div id="wrapper">
                <div className="d-flex flex-column" id="content-wrapper">
                  <div id="content">
                    <div>
                      <div class="container">
                        <table class="table table-hover table-custom">
                          <thead class="thead-light">
                            <tr>
                              <th>Item</th>
                              <th>Date</th>
                              <th>Status</th>
                            </tr>
                          </thead>
                          <tbody>
                            <tr>
                              <td>Opened</td>
                              <td>Friday, 29 September 2023, 12:00 AM</td>
                              <td>-</td>
                            </tr>
                            <tr>
                              <td>Due</td>
                              <td>Friday, 20 October 2023, 11:59 PM</td>
                              <td>-</td>
                            </tr>
                            <tr>
                              <td>Late Submission</td>
                              <td>Not applicable</td>
                              <td>Not Allowed</td>
                            </tr>
                          </tbody>
                        </table>
                      </div>
                      <div className="feedback-container">
                        <div className="feedback-card">
                          <h1 className="text-center">Submission Details</h1>
                          <h2 className="text-center mt-3">
                            Lab Objectives: Two-dimensional lists. Numpy.
                          </h2>

                          <div className="feedback-card-body">
                            <p>
                              <strong>Submission Status:</strong> Submitted
                            </p>
                            <p>
                              <strong>Grading Status:</strong> Graded
                            </p>
                            <p>
                              <strong>Time Remaining:</strong> Assignment was
                              submitted 20 hours 46 mins early
                            </p>
                            <p>
                              <strong>Last Modified:</strong> Friday, 29
                              September 2023, 12:00 AM
                            </p>
                            <p>
                              <strong>File Submissions:</strong>{" "}
                              Lab06_Yildirim_Elif.zip
                            </p>
                          </div>
                        </div>
                      </div>

                      <div className="feedback-container">
                        <div className="feedback-card">
                          <h1 className="text-center">Feedback</h1>
                          <h2 className="text-center mt-3">
                            Lab Objectives: Two-dimensional lists. Numpy.
                          </h2>

                          <div className="feedback-card-body">
                            <p>
                              <strong>Grade:</strong> 90/100
                            </p>
                            <p>
                              <strong>Is plagiarized:</strong> No
                            </p>
                            <p>
                              <strong>Number of test cases passed:</strong> 9
                            </p>
                            <p>
                              <strong>Number of test cases failed:</strong> 1
                            </p>
                            <p>
                              <strong>Graded on:</strong> Wednesday, 11 October
                              2023, 10:00 AM
                            </p>
                            <p>
                              <strong>Graded by:</strong> Mustafa Çelik
                            </p>
                            <p>
                              <strong>Feedback Comment:</strong> In part 3, the
                              calculation of the average cases per 1 million is
                              incorrect, therefore 10 points were subtracted.
                            </p>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>

              <div className="row pt-5">
                <div className="col-md-8 text-center text-md-start mx-auto">
                  <div className="text-center">
                    <button
                      className="btn btn-primary shadow"
                      role="button"
                      onMouseEnter={() => setButtonHovered(true)}
                      onMouseLeave={() => setButtonHovered(false)}
                      style={{
                        background: buttonHovered
                          ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                          : "#ffffff",
                        color: buttonHovered ? "#ffffff" : "#a50bf6",
                        boxShadow:
                          "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                        borderRadius: 13,
                        borderWidth: 3,
                        marginBottom: 40,
                        marginTop: 15,
                        borderColor: buttonHovered
                          ? "var(--bs-navbar-active-color)"
                          : "#a50bf6",
                      }}
                    >
                      Complain your grade
                    </button>
                  </div>
                </div>
              </div>
            </body>
          </div>
        </section>
      </div>
    </>
  );
};

export default UploadedLab;
