import React, { useState, useEffect } from "react";
import logo from "./assets/img/chatbot/logo.png";
import { useNavigate } from "react-router-dom";
import { jwtDecode } from 'jwt-decode';

export const NavBar = ({ activeSection, isDarkMode }) => {
  const [logoutButtonHovered, setLogoutButtonHovered] = useState(false);
  const [dashboardLink, setDashboardLink] = useState("/"); 
  
  useEffect(() => {
    const colors = isDarkMode ? ["#555", "#777"] : ["#2B0AFF", "#C307F9"]; // Example gradient for dark mode
    applyTextGradient("headerText", ['#2B0AFF', '#C307F9', '#EA38C1', '#FF8CAF', '#FB8F8B']);
  }, []);


  useEffect(() => {
    const token = localStorage.getItem('jwtToken');
    const userId = localStorage.getItem('userId'); 
    if (token) {
      try {
        const decodedToken = jwtDecode(token);
        const roles = decodedToken.roles || [];
        // Determine the appropriate dashboard link based on roles
        if (roles.includes('ROLE_INSTRUCTOR')) {
          setDashboardLink("/dashboardInst");
        } 
        else if(roles.includes('ROLE_TUTOR')){
          setDashboardLink("/dashboardInst");
        }
        else if(roles.includes('ROLE_TA')){
          setDashboardLink("/dashboardTA");
        }
        else if (roles.includes('ROLE_STUDENT')) {
          setDashboardLink("/dashboardStu");
        } else {
          console.log('User role not recognized.');
        }
      } catch (error) {
        console.error('Error decoding token:', error);
      }
    }
  }, []); 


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

  const handleProfileClick = () => {
    navigate("/profile");
  };

  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('jwtToken');
    localStorage.removeItem('roles');
    localStorage.removeItem('uploadKey');
    console.log('Token after logout:', localStorage.getItem('jwtToken')); // Should log null
    navigate("/");
  };

  return (
    <nav
      className={`navbar navbar-expand-md fixed-top navbar-shrink py-3 ${
        isDarkMode ? "navbar-dark" : "navbar-light"
      }`}
      id="mainNav"
      style={{
        background: isDarkMode ? "#171616" : "#ffffff", // Dark mode background
        color: isDarkMode ? "#ffffff" : "#0077ff", // Text color for dark mode
        boxShadow: isDarkMode
          ? "0px 0px 13px 2px #000"
          : "0px 0px 13px 2px #bec1de", // Optional: Shadow color for dark mode
      }}
    >
      <div className="container">
        <img
          src={logo}
          width={51}
          height={51}
          style={{ paddingRight: 0, marginRight: 6 }}
        />
        <a className="navbar-brand d-flex align-items-center" href={dashboardLink}
>
          <span
            style={{ color: isDarkMode ? "#ffffff" : "#1d0042" }} // Text color for dark mode
          >
            CODED.
          </span>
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
            {/* <li className="nav-item">
              <a
                className={`nav-link ${
                  activeSection === "dashboard" ? "fw-bold" : ""
                }`}
                href={dashboardLink}
                style={{ color: isDarkMode ? "#ffffff" : "#1d0042" }} // Text color for dark mode
              >
                Dashboard
              </a>
            </li> */}
            {/* <li className="nav-item">
              <a
                className={`nav-link ${
                  activeSection === "chatbot" ? "fw-bold" : ""
                }`}
                href="/chatbot"
                style={{ color: isDarkMode ? "#ffffff" : "#1d0042" }} // Text color for dark mode
              >
                Chatbot
              </a>
            </li> */}
            <li className="nav-item" />
            {/* <li className="nav-item">
              <a
                className="nav-link"
                href="contacts.html"
                style={{ color: isDarkMode ? "#ffffff" : "#1d0042" }} // Text color for dark mode
              >
                Contact Us
              </a>
            </li> */}
          </ul>
          <a href="/profile" style={{ textDecoration: "none" }}>
            <span
              onClick={handleProfileClick}
              style={{
                marginRight: "0.5em",
                color: "#a50bf6",
                fontWeight: "bold",
                cursor: "pointer",
              }}
            >
              Profile
            </span>
          </a>
          <button
            className="btn btn-primary shadow"
            role="button"
            onMouseEnter={() => setLogoutButtonHovered(true)}
            onMouseLeave={() => setLogoutButtonHovered(false)}
            style={{
              background: logoutButtonHovered
                ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)`
                : "#ffffff",
              color: logoutButtonHovered ? "#ffffff" : "#a50bf6",
              boxShadow:
                "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
              borderRadius: 13,
              borderWidth: 3,
              borderColor: logoutButtonHovered ? "#ffffff" : "#a50bf6",
            }}
            onClick={handleLogout}
          >
            Log Out
          </button>
        </div>
      </div>
    </nav>
  );
};

export default NavBar;
