import React from 'react';
import './UserInfo.css'; // Assuming you have a separate CSS file for user styles

const UserInfo = ({ user }) => {
  // Function to get initials from the user's name
  const getInitials = (name) => {
    return name.split(' ').map((n) => n[0]).join('');
  };

  return (
    <div className="user-info">
      <div className="user-avatar">
        {/* Display dynamic initials */}
        <span>{getInitials(user.name)}</span>
      </div>
      <div className="user-name-and-details">
        {/* Display dynamic user name */}
        <div className="user-name">
          <span>{user.name} {user.surname} </span>
        </div>
        {/* Display dynamic user department */}
        <div className="user-department">
          <span>{user.department}</span>
        </div>
        {/* Display dynamic user school ID */}
        <div className="user-id">
          <span>{user.schoolId}</span>
        </div>
      </div>
    </div>
  );
};

export default UserInfo;
