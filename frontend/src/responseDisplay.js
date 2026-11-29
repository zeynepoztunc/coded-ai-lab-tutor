import React from 'react';

const ResponseDisplay = ({ responseText }) => {
  // Function to format response text into HTML
  const formatResponse = (text) => {
    // Example: Wrapping the text in a div with a class for styling
    // You might want to include more complex logic here depending on your formatting needs
    return `<div class="formatted-response">${text}</div>`;
  };

  return (
    <div
      className="response-container"
      dangerouslySetInnerHTML={{ __html: formatResponse(responseText) }}
    />
  );
};

export default ResponseDisplay;
