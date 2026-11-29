
import './assets/bootstrap/css/bootstrap.min.css';
import './Chatbot.css';
import logo from "./assets/img/chatbot/logo.png";
import Footer from './Footer';
import React, { useState, useEffect } from 'react';

export const Landing = () => {
  const [buttonHovered, setButtonHovered] = useState(false);

  useEffect(() => {
    applyTextGradient(['codedText', 'codedText2', 'virtualLabText'], [
      [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
      [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]],
      [[43, 10, 255], [195, 7, 249], [234, 56, 193], [255, 140, 175], [251, 143, 139]]
    ]);
  }, []);

  function applyTextGradient(elementIds, colorArrays) {
    elementIds.forEach((elementId, index) => {
      var element = document.getElementById(elementId);
      if (element) {
        if (Array.isArray(colorArrays[index])) {
          const gradientColors = colorArrays[index].map(color => `rgb(${color.join(',')})`);
          element.style.background = `linear-gradient(to right, ${gradientColors.join(', ')})`;
          element.style.webkitBackgroundClip = 'text';
          element.style.color = 'transparent';
          element.style.display = 'inline-block';
        } else {
          console.error(`Invalid color array for ${elementId}`);
        }
      }
    });
  }

  return (
    <>
      <meta charSet="utf-8" />
      <meta
        name="viewport"
        content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
      />
      <title>Home - Brand</title>
      <link
        rel="stylesheet"
        href="./assets/bootstrap/css/bootstrap.min.css"
      />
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
              {/* <li className="nav-item">
                <a
                  className="nav-link"
                  href="contacts.html"
                  style={{ color: "#1d0042" }}
                >
                  Contacts
                </a>
              </li> */}
              <li className="nav-item">
                <a
                  className="nav-link"
                  href="ForgetPassword"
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
              Log in
            </a>
          </div>
        </div>
      </nav>
      <header className="pt-5" style={{ background: "#ffffff" }}>
        <div className="container pt-4 pt-xl-5">
          <div className="row pt-5">
            <div className="col-md-8 text-center text-md-start mx-auto">
              <div className="text-center">
                <h1 className="display-4 fw-bold mb-5" style={{ color: "#1d0042" }}>
                  Welcome to&nbsp;
                  <span
                    id="codedText"
                  >
                    CODED.
                  </span>
                </h1>
                <p className="fs-5 text-muted mb-5">
                  Your Virtual Lab Tutor.
                </p>
              </div>
            </div>

            <div className="text-center position-relative">
              <img
                className="img-fluid"
                src="../assets/img/illustrations/meeting.svg"
                style={{ width: 800 }}
              />
            </div>

          </div>
        </div>
      </header>

      <section id="features">
        <div className="container py-4 py-xl-5">
          <div className="row mb-5">
            <div className="col-md-8 col-xl-6 text-center mx-auto">
              <h2 className="display-4 fw-bold mb-5" style={{ color: "#1d0042" }}>
                What is&nbsp;
                <span
                  id="codedText2"
                >
                  CODED?
                </span>
              </h2>
              <p className="text-muted">
                "Coded." is a web application for CS and CTIS labs, offering an integrated chatbot for lab queries and guiding students to write clean code while detecting potential issues.
              </p>
            </div>
          </div>
          <div className="row">
            <div className="col-md-6">
              <h3 className="display-6 fw-bold pb-md-4">
                Features that will help with your&nbsp;
                <span
                  id="virtualLabText"
                >
                  lab
                </span>
              </h3>
            </div>
            <div className="col-md-6 pt-4">

            </div>
          </div>
          <div className="row gy-4 gy-md-0">
            <div className="col-md-6 d-flex d-sm-flex d-md-flex justify-content-center align-items-center justify-content-md-start align-items-md-center justify-content-xl-center">
              <div>
                <div className="row gy-2 row-cols-1 row-cols-sm-2">
                  <div className="col text-center text-md-start">
                    <div className="d-flex justify-content-center align-items-center justify-content-md-start">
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
                        className="icon icon-tabler icon-tabler-sun fs-3 text-primary bg-secondary"
                      >
                        <path stroke="none" d="M0 0h24v24H0z" fill="none" />
                        <circle cx={12} cy={12} r={4} />
                        <path d="M3 12h1m8 -9v1m8 8h1m-9 8v1m-6.4 -15.4l.7 .7m12.1 -.7l-.7 .7m0 11.4l.7 .7m-12.1 -.7l-.7 .7" />
                      </svg>
                      <h5 className="fw-bold mb-0 ms-2">Chatbot Assistance</h5>
                    </div>
                    <p className="text-muted my-3">
                      Answering your questions without revealing the "exact" answer.
                    </p>
                  </div>
                  <div className="col text-center text-md-start">
                    <div className="d-flex justify-content-center align-items-center justify-content-md-start">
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
                        className="icon icon-tabler icon-tabler-sun fs-3 text-primary bg-secondary"
                      >
                        <path stroke="none" d="M0 0h24v24H0z" fill="none" />
                        <circle cx={12} cy={12} r={4} />
                        <path d="M3 12h1m8 -9v1m8 8h1m-9 8v1m-6.4 -15.4l.7 .7m12.1 -.7l-.7 .7m0 11.4l.7 .7m-12.1 -.7l-.7 .7" />
                      </svg>
                      <h5 className="fw-bold mb-0 ms-2">Similarity Check</h5>
                    </div>
                    <p className="text-muted my-3">
                      Similarity check among codes on Github/sections/all past codes/class.

                    </p>
                  </div>
                  <div className="col text-center text-md-start">
                    <div className="d-flex justify-content-center align-items-center justify-content-md-start">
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
                        className="icon icon-tabler icon-tabler-sun fs-3 text-primary bg-secondary"
                      >
                        <path stroke="none" d="M0 0h24v24H0z" fill="none" />
                        <circle cx={12} cy={12} r={4} />
                        <path d="M3 12h1m8 -9v1m8 8h1m-9 8v1m-6.4 -15.4l.7 .7m12.1 -.7l-.7 .7m0 11.4l.7 .7m-12.1 -.7l-.7 .7" />
                      </svg>
                      <h5 className="fw-bold mb-0 ms-2">Clean Code Evaluator
                      </h5>
                    </div>
                    <p className="text-muted my-3">
                      Checks code quality and security.

                    </p>
                  </div>
                  <div className="col text-center text-md-start">
                    <div className="d-flex justify-content-center align-items-center justify-content-md-start">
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
                        className="icon icon-tabler icon-tabler-sun fs-3 text-primary bg-secondary"
                      >
                        <path stroke="none" d="M0 0h24v24H0z" fill="none" />
                        <circle cx={12} cy={12} r={4} />
                        <path d="M3 12h1m8 -9v1m8 8h1m-9 8v1m-6.4 -15.4l.7 .7m12.1 -.7l-.7 .7m0 11.4l.7 .7m-12.1 -.7l-.7 .7" />
                      </svg>
                      <h5 className="fw-bold mb-0 ms-2">Test Case Runner</h5>
                    </div>
                    <p className="text-muted my-3">
                      Testing the code with minimal effort.

                    </p>
                  </div>
                </div>
              </div>
            </div>
            <div className="col-md-6 order-first order-md-last">
              <div>
                <img
                  className="rounded img-fluid w-100 fit-cover"
                  style={{ minHeight: 300 }}
                  src="../assets/img/illustrations/teamwork.svg"
                />
              </div>
            </div>
          </div>
        </div>
      </section>
      <Footer />
    </>


  );
}
export default Landing;