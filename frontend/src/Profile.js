import './assets/bootstrap/css/bootstrap.min.css';
import React, { useState, useEffect } from 'react';
import './profile.css';
import NavBar from './NavBar';
import Footer from './Footer';
import { useParams } from 'react-router-dom';
import axios from 'axios';
import { jwtDecode } from 'jwt-decode';
import { Modal, Button, Input, notification } from 'antd';
import { LockOutlined } from '@ant-design/icons';




export const Profile = () => {
    const [changeProfileButtonHovered, setChangeProfileButtonHovered] = useState(false);
    const [logoutButtonHovered, setLogoutButtonHovered] = useState(false);
    const [user, setUser] = useState(null); // Define setUserId
    const [userData, setUserData] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [courses, setCourses] = useState([]);
    const [isModalVisible, setIsModalVisible] = useState(false);
    const [newPassword, setNewPassword] = useState('');
    const [newPasswordRepeat, setNewPasswordRepeat] = useState('');


    // function applyTextGradient(elementId, colors) {
    //   var element = document.getElementById(elementId);
    //   if (element) {
    //       element.style.background = `linear-gradient(to right, ${colors.join(', ')})`;
    //       element.style.webkitBackgroundClip = 'text';
    //       elemesnt.style.color = 'transparent';
    //       element.style.display = 'inline-block';
    //   }
    // }

 
    // // Second useEffect for applying text gradient
    // useEffect(() => {
    //     applyTextGradient('headerText', ['#2B0AFF', '#C307F9']);
    // }, []);

    const showModal = () => {
  setIsModalVisible(true);
};

const handleOk = async () => {
  if (newPassword !== newPasswordRepeat) {
    notification.error({
      message: 'Password Mismatch',
      description: 'The passwords do not match. Please enter the same password in both fields.',
      duration: 4.5,
    });
    return;
  }

  setIsModalVisible(false);
  try {
    const response = await axios.post(`http://localhost:8001/passwords/ChangePassword?email=${encodeURIComponent(user?.email)}&password=${encodeURIComponent(newPassword)}`, {

    });
    if (response.status === 200) {
      notification.success({
        message: 'Password Successfully Changed',
        description: 'Your password has been successfully updated.',
        duration: 4.5
      });
    } else {
      throw new Error('Server responded with an error.');
    }
  } catch (error) {
    notification.error({
      message: 'Password Change Failed',
      description: error.response?.data?.message || 'There was an error updating your password. Please try again later.',
      duration: 4.5
    });
  }
};



const handleCancel = () => {
  setIsModalVisible(false);
};
const handlePasswordChange = (e) => {
  setNewPassword(e.target.value);
};

const handlePasswordRepeatChange = (e) => {
  setNewPasswordRepeat(e.target.value);
};


      useEffect(() => {
        const userId = localStorage.getItem('userId'); 
        const jwtToken = localStorage.getItem('jwtToken'); // Retrieve the stored JWT token
    
        const fetchUser = async () => {
          if (!userId) {
            console.error('User ID is not available.');
            return;
          }
    
          try {
            const response = await axios.get(`http://localhost:8080/user/${userId}`, {
                headers: {
                    'Authorization': `Bearer ${jwtToken}`
                }
            });
            console.log("Fetched User:", response.data);
            setUser(response.data);
            // If courses are part of the response and need to be set here,
            // You can directly call setCourses here since it's now declared at the component level
            // Example: setCourses(response.data.courses);
          } catch (error) {
            console.error('Failed to fetch user:', error);
          }
        };
    
        fetchUser();
      }, []); 

      useEffect(() => {
        const fetchCourses = async () => {
          const jwtToken = localStorage.getItem('jwtToken');
          if (!jwtToken) {
            console.error('JWT token is not available.');
            return;
          }
          
          const userId = localStorage.getItem('userId');
          if (!userId) {
            console.error('User ID is not available.');
            return;
          }
    
          // Decode the JWT token to get user info
          const decodedToken = jwtDecode(jwtToken);
          const roles = decodedToken.roles || [];
          
    
          // Determine the endpoint based on the user type
          let endpoint;
          if (roles.includes('ROLE_STUDENT')) {
            endpoint = `http://localhost:8080/course/student/${userId}/courses`;
          } else if (roles.includes('ROLE_INSTRUCTOR')) {
            endpoint = `http://localhost:8080/course/instructor/${userId}`;
          } else if (roles.includes('ROLE_TA')) {
            //do nothing for now
          } else if (roles.includes('ROLE_TUTOR')) {
            //do nothing for now
          } 
          else {
            console.error('Unknown user type:', roles);
            return;
          }
    
          try {
            const response = await axios.get(endpoint, {
              headers: {
                'Authorization': `Bearer ${jwtToken}`
              }
            });
            console.log(`Fetched Courses for user id  ${userId}:`, response.data);
            setCourses(response.data);
          } catch (error) {
            console.error('Failed to fetch courses:', error);
          }
        };
        
        fetchCourses();
      }, []);

     
      
    

    
    

    return (
        <html
  key="1"
  data-bs-theme="light"
  lang="en"
>
  <head>
    <meta charSet="utf-8" />
    <meta
      content="width=device-width, initial-scale=1.0, shrink-to-fit=no"
      name="viewport"
    />
    <title>
      Profile - Brand
    </title>
    <link rel="stylesheet" href="./profile.css"/>
    <link
      href="assets/bootstrap/css/bootstrap.min.css"
      rel="stylesheet"
    />
    <link
      href="https://fonts.googleapis.com/css?family=Nunito:200,200i,300,300i,400,400i,600,600i,700,700i,800,800i,900,900i&display=swap"
      rel="stylesheet"
    />
    <link
      href="assets/fonts/fontawesome-all.min.css"
      rel="stylesheet"
    />
  </head>
  <body
    id="page-top"
    style={{
      background: '#3c76ad'
    }}
  >
    {'    '}
    <div
      className="text-dark"
      id="wrapper"
      style={{
        color: '#3c76ad'
      }}
    >
      {'        '}
      <div
        className="d-flex flex-column"
        id="content-wrapper"
      >
        {'            '}
        <div
          id="content"
          style={{
            background: '#ffffff',
            borderColor: '#C307F9',
            color: '#ffffff'
          }}
        >
          <NavBar></NavBar>
          <div
            className="container-fluid"
            style={{
              background: '#ffffff',
              marginTop: '-25px',
              paddingTop: '0px'
            }}
          >
           
            <h2 className="display-6 fw-bold mb-3" style={{ color: "#3c76ad",  fontFamily: 'Raleway, "Helvetica"',
                marginLeft: '21px',
                marginTop: '140px',
                paddingTop: '0px' }}>
                <span className="underline pb-1" id="headerText">
                    <strong>Profile</strong>
                </span>
            </h2>
            {'                    '}
            <div className="row mb-3">
              {'                        '}
              <div
                className="col-lg-4"
                style={{
                  marginLeft: '-31px',
                  marginRight: '8px',
                  paddingLeft: '59px',
                  paddingRight: '59px'
                }}
              >
                {'                            '}
                <div className="card mb-3"  style={{
                            borderRadius: 13,
                        }}>
                  {'                                '}
                  <div
                    className="card-body text-center shadow"
                    style={{
                      paddingBottom: '0px',
                      
                    }}
                  >
                    <img
                      className="rounded-circle mb-3 mt-4"
                      height="160"
                      src="assets/img/brands/avatar.webp"
                      width="160"
                    />
                    {'                                    '}
                    {/* <div className="mb-3">
                      <button
                        className="btn btn-primary shadow"
                        role="button"
                        onMouseEnter={() => setChangeProfileButtonHovered(true)}
                        onMouseLeave={() => setChangeProfileButtonHovered(false)}
                        style={{
                            background: changeProfileButtonHovered ? `linear-gradient(to right, #C307F9, #EA38C1,  #FB8F8B)` : "#ffffff",
                            color: changeProfileButtonHovered ? "#ffffff" : "#a50bf6",
                            boxShadow: "0px 0px 8px 7px var(--bs-navbar-active-color), 0px 0px",
                            borderRadius: 13,
                            borderWidth: 3,
                            borderColor: changeProfileButtonHovered ? "#ffffff" : "#a50bf6"
                        }}
                      >
                        Change Photo
                      </button>
                    </div> */}
                    {'                                '}
                  </div>
                  {'                            '}
                </div>
                <div className="card shadow mb-4" style={{ 
                        borderRadius: "13px",
                        fontFamily: 'Raleway, "Helvetica"', 
                        display: 'block',
                        marginTop: '0.5rem',
                        fontSize: '1.5rem', // Larger font size for "John"
                        fontWeight: 'bold', // Bold text for "John"
                        color: '#333' // Optional: Change color to make it more noticeable
                    }}>
                  <div className="card-header py-3">
                    <h6
                      className="text-primary fw-bold m-0"
                      style={{ 
                        borderRadius: "13px",
                        fontFamily: 'Raleway, "Helvetica"', 
                        display: 'block',
                        marginTop: '0.5rem',
                        fontSize: '1.5rem', // Larger font size for "John"
                        fontWeight: 'bold', // Bold text for "John"
                        color: '#333' // Optional: Change color to make it more noticeable
                    }}
                
                    >
                      Courses
                    </h6>
                  </div>
-                 <div className="card-body">
                      {courses.map((course, index) => (
                        <h4
                          key={index}
                          className="small fw-bold"
                          style={{
                            fontFamily: 'Raleway, "Helvetica"', 
                            display: 'block',
                            marginTop: '0.5rem',
                            fontSize: '0.9rem', 
                            fontWeight: 'bold', 
                            color: '#333'
                          }}
                        >
                          - {course.courseName} 
                        </h4>
                      ))}
                    </div>

-                </div>
              </div>
              {'                        '}
              <div className="col-lg-8">
                {'                            '}
                <div className="row mb-3 d-none">
                  {'                                '}
                  <div className="col">
                    {'                                    '}
                    <div className="card text-white bg-primary shadow">
                      {'                                        '}
                      <div className="card-body">
                        {'                                            '}
                        <div className="row mb-2">
                          {'                                                '}
                          <div className="col">
                            {'                                                    '}
                            <p className="m-0">
                              Peformance
                            </p>
                            {'                                                    '}
                            <p className="m-0">
                              <strong>
                                65.2%
                              </strong>
                            </p>
                            {'                                                '}
                          </div>
                          {'                                                '}
                          <div className="col-auto">
                            <i className="fas fa-rocket fa-2x" />
                          </div>
                          {'                                            '}
                        </div>
                        {'                                            '}
                        
                        {'                                        '}
                      </div>
                      {'                                    '}
                    </div>
                    {'                                '}
                  </div>
                  {'                                '}
                  <div className="col">
                    {'                                    '}
                    <div className="card text-white bg-success shadow" >
                      {'                                        '}
                      <div className="card-body">
                        {'                                            '}
                        <div className="row mb-2">
                          {'                                                '}
                         
                          {'                                                '}
                          <div className="col-auto">
                            <i className="fas fa-rocket fa-2x" />
                          </div>
                          {'                                            '}
                        </div>
                        {'                                            '}
                        
                        {'                                        '}
                      </div>
                      {'                                    '}
                    </div>
                    {'                                '}
                  </div>
                  {'                            '}
                </div>
                {'                            '}
                <div className="row">
                  {'                                '}
                  <div
                    className="col"
                   
                    style={{ 
                      marginLeft: '0px',
                      marginRight: '71px',
                      paddingRight: '0px',

                     
                  }}
              
                  >
                    {'                                    '}
                    <div
                      className="card shadow mb-3"
                      style={{
                        marginRight: '-74px'
                        
                      }}
                    >
                      {'                                        '}
                      <div className="card-header py-3">
                        {'                                            '}
                      
                        <label>
                        <h6
                      className="text-primary fw-bold m-0"
                      style={{ 
                        fontFamily: 'Raleway, "Helvetica"', 
                        display: 'block',
                        marginTop: '0.5rem',
                        fontSize: '1.5rem', // Larger font size for "John"
                        fontWeight: 'bold', // Bold text for "John"
                        color: '"#3c76ad"', 
                        borderRadius: "13px",
                        // Optional: Change color to make it more noticeable
                    }}
                
                    >
                      User Information
                    </h6>
                                </label>
                        {'                                        '}
                      </div>
                      {'                                        '}
                      <div
                        className="card-body"
                        style={{
                          borderRadius: "13px",
                        fontFamily: 'Raleway, "Helvetica"', 
                        display: 'block',
                        marginTop: '0.5rem',
                        fontWeight: 'bold', // Bold text for "John"
                        color: '#333', 

                          marginBottom: '-12px',
                          marginRight: '47px',
                          paddingBottom: '52px',
                          paddingRight: '0px'
                        }}
                      >
                        {'                                            '}
                        <form>
                          {'                                                '}
                          <div className="row">
                            {'                                                    '}
                            <div className="col">
                                <div className="mb-3">
                                <label
                                    className="form-label"
                                    htmlFor="first_name"
                                    style={{
                                        fontFamily: 'Raleway, "Helvetica"',
                                        fontSize: '1.25rem',
                                        fontWeight: 'bold'
                                    }}
                                >
                                    <strong>Name</strong>
                                </label>
                                <span 
                                    id="first_name" 
                                    name="first_name" 
                                    style={{ 
                                        fontFamily: 'Raleway, "Helvetica"', 
                                        display: 'block',
                                        marginTop: '0.5rem',
                                        fontSize: '0.9 rem', 
                                        fontWeight: 'bold', // Bold text for "John"
                                        color: '#333' // Optional: Change color to make it more noticeable
                                    }}
                                >
                                       {user?.name} {user?.surname}   
                                </span>


                                </div>
                            </div>

                            {'                                                    '}
                            <div className="col">
                            <label
                                className="form-label"
                                htmlFor="first_name"
                                style={{
                                    fontFamily: 'Raleway, "Helvetica"',
                                    fontSize: '1.25rem',
                                    fontWeight: 'bold'
                                }}
                            >
                                <strong>Email</strong>
                            </label>
                            <span 
                                id="email" 
                                name="email" 
                                style={{ 
                                    fontFamily: 'Raleway, "Helvetica"', 
                                    display: 'block',
                                    marginTop: '0.5rem',
                                    fontSize: '0.9rem', // Larger font size for "John"
                                    fontWeight: 'bold', // Bold text for "John"
                                    color: '#333' // Optional: Change color to make it more noticeable
                                }}
                            >
                                 {user?.email}   
                            </span>

                            </div>
                            {'                                                '}
                          </div>
                          {'                                                '}
                          <div className="row">
                            {'                                                    '}
                            <div
                              className="col"
                              style={{
                                marginTop: '27px'
                              }}
                            >
                              {'                                                        '}
                              <div className="mb-3">
                                {'                                                            '}
                                <div className="mb-3">
                                <label
                                    className="form-label"
                                    htmlFor="first_name"
                                    style={{
                                        fontFamily: 'Raleway, "Helvetica"',
                                        fontSize: '1.25rem',
                                        fontWeight: 'bold'
                                    }}
                                >
                                    <strong>Password</strong>
                                </label>
                                <span 
                                    id="first_name" 
                                    name="first_name" 
                                    style={{ 
                                        fontFamily: 'Raleway, "Helvetica"', 
                                        display: 'block',
                                        marginTop: '0.5rem',
                                        fontSize: '0.9 rem', // Larger font size for "John"
                                        fontWeight: 'bold', // Bold text for "John"
                                        color: '#333' // Optional: Change color to make it more noticeable
                                    }}
                                >
                                    ********
                                </span>

                                  <label
                                    className="form-label"
                                    htmlFor="email"
                                    style={{
                                      color: '#C307F9',
                                      fontFamily: 'Raleway, "Helvetica"',
                                      fontSize: '14px',
                                      fontWeight: 'bold',
                                      marginLeft: '1px',
                                      paddingLeft: '0px',
                                      paddingBottom: '-10px',
                                      textDecoration: 'underline'
                                    }}
                                  >
                                    <Button type="primary" onClick={showModal}>
  Change Password
</Button>
<Modal
  title={<><LockOutlined style={{ color: '#1890ff', marginRight: 8 }} /> Change Your Password</>}
  visible={isModalVisible}
  onOk={handleOk}
  onCancel={handleCancel}
  footer={[
    <Button key="back" onClick={handleCancel}>
      Cancel
    </Button>,
    <Button
      key="submit"
      type="primary"
      onClick={handleOk}
      disabled={!newPassword || !newPasswordRepeat || newPassword !== newPasswordRepeat}
    >
      Change Password
    </Button>,
  ]}
>
  <Input.Password
    placeholder="Enter your new password"
    value={newPassword}
    onChange={handlePasswordChange}
    style={{ marginBottom: '10px' }}
  />
  <Input.Password
    placeholder="Re-enter your new password"
    value={newPasswordRepeat}
    onChange={handlePasswordRepeatChange}
  />
</Modal>

                                  </label>
                                </div>
                                {'                                                            '}
                                <div
                                  className="mb-3"
                                  style={{
                                    marginTop: '0px',
                                    paddingBottom: '0px'
                                  }}
                                >
                                  <label
                                    className="form-label"
                                    htmlFor="first_name"
                                    style={{
                                        fontFamily: 'Raleway, "Helvetica"',
                                        fontSize: '1.25rem',
                                        fontWeight: 'bold'
                                    }}
                                >
                                    <strong>University ID</strong>
                                </label>
                                <span 
                                    id="first_name" 
                                    name="first_name" 
                                    style={{ 
                                        fontFamily: 'Raleway, "Helvetica"', 
                                        display: 'block',
                                        marginTop: '0.5rem',
                                        fontSize: '0.9 rem', // Larger font size for "John"
                                        fontWeight: 'bold', // Bold text for "John"
                                        color: '#333' // Optional: Change color to make it more noticeable
                                    }}
                                >
                                   {user?.school_id} 

                                </span>
                            </div>
                                {'                                                        '}
                              </div>
                              {'                                                    '}
                            </div>
                            {'                                                    '}
                            <div
                              className="col"
                              style={{
                                marginBottom: '-28px',
                                marginTop: '27px',
                                paddingBottom: '0px',
                                paddingTop: '0px'
                              }}
                            >
                              {'                                                        '}
                              <div
                                className="mb-3"
                                style={{
                                  marginBottom: '35px',
                                  marginTop: '-1px',
                                  paddingBottom: '0px',
                                  paddingTop: '0px'
                                }}
                              >
                                 <label
                                    className="form-label"
                                    htmlFor="first_name"
                                    style={{
                                        fontFamily: 'Raleway, "Helvetica"',
                                        fontSize: '1.25rem',
                                        fontWeight: 'bold'
                                    }}
                                >
                                    <strong>University Name</strong>
                                </label>
                                <span 
                                    id="first_name" 
                                    name="first_name" 
                                    style={{ 
                                        fontFamily: 'Raleway, "Helvetica"', 
                                        display: 'block',
                                        marginTop: '0.5 rem',
                                        fontSize: '0.9rem', // Larger font size for "John"
                                        fontWeight: 'bold', // Bold text for "John"
                                        color: '#333' // Optional: Change color to make it more noticeable
                                    }}
                                >
                                    {user?.universityName} 
                                </span>
                              </div>
                              {'                                                        '}
                              <div
                                className="mb-3"
                                style={{
                                  marginBottom: '35px',
                                  marginTop: '65px',
                                  paddingBottom: '0px',
                                  paddingTop: '0px'
                                }}
                              >
                                <label
                                    className="form-label"
                                    htmlFor="first_name"
                                    style={{
                                        fontFamily: 'Raleway, "Helvetica"',
                                        fontSize: '1.25rem',
                                        fontWeight: 'bold'
                                    }}
                                >
                                    <strong>Department</strong>
                                </label>
                                <span 
                                    id="first_name" 
                                    name="first_name" 
                                    style={{ 
                                        fontFamily: 'Raleway, "Helvetica"', 
                                        display: 'block',
                                        marginTop: '0.5rem',
                                        fontSize: '0.9 rem', // Larger font size for "John"
                                        fontWeight: 'bold', // Bold text for "John"
                                        color: '#333' // Optional: Change color to make it more noticeable
                                    }}
                                >
                                   {user?.department} 

                                </span>
                              </div>
                              {'                                                    '}
                            </div>
                            {'                                                '}
                          </div>
                          {'                                            '}
                        </form>
                        {'                                        '}
                      </div>
                      {'                                    '}
                    </div>
                    {'                                '}
                  </div>
                  {'                            '}
                </div>
                {'                        '}
              </div>
              {'                    '}
            </div>
            {'                '}
          </div>
          {'            '}
        </div>
       <Footer></Footer>
        {'        '}
      </div>
     
      {'    '}
    </div>
    {'    '}
    <script src="assets/bootstrap/js/bootstrap.min.js" />
    {'    '}
    <script src="assets/js/bs-init.js" />
    {'    '}
    <script src="assets/js/theme.js" />

  </body>
</html>


    );
}

export default Profile;