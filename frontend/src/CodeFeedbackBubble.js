// Bubble.js
import React from 'react';
import './Bubble.css';
import './CodeAnalysis.css';

const CodeFeedbackBubble = ({ id, content, issue, onClose, isSelected, onClick, isDarkMode, type, fullName, lineOfCode}) => {
  
  const bubbleClasses = `bubble ${isSelected ? 'edge-highlight' : 'moving'} ${isDarkMode ? 'dark-mode' : ''}`;
 
  return (
    <div className={bubbleClasses} onClick={() => onClick(id)}>
      <h4>Code Feedback By: {fullName}</h4>
      <p><strong>{lineOfCode}</strong></p>

      <p>{content}</p>
      <div className="bubble-details">
      </div>
    </div>
  );
};

export default CodeFeedbackBubble;
