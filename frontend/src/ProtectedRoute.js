// ProtectedRoute.js
import React from 'react';
import { Navigate } from 'react-router-dom';

const isAuthenticated = () => {
  // Your logic here to check if the user is authenticated
  // For example, check if a valid JWT token is stored in localStorage
  return localStorage.getItem('jwtToken') !== null;
};

const ProtectedRoute = ({ children }) => {
  if (!isAuthenticated()) {
    // User not authenticated, redirect to login
    return <Navigate to="/login" replace />;
  }
  // User authenticated, render the children components
  return children;
};

export default ProtectedRoute;

