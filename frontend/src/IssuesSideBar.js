import React from "react";
import "./Sidebar.css"; // Ensure your CSS file contains necessary styles

import PropTypes from 'prop-types';

class IssueSideBar extends React.Component {
  constructor(props) {
      super(props);
      this.state = {
          right: 0, // Initial right position
          isDragging: false,
          originalX: 0,
          sidebarWidth: 300, // Assuming a fixed width for the sidebar; adjust as needed
      };
  }
  
  // Event handler to initiate resizing
  startDrag = (e) => {
      // Prevent dragging from initiating when clicking inside the bubble container
      if (e.target !== this.draggableRef.current) return;

      e.preventDefault();
      this.setState({
          isDragging: true,
          originalX: e.clientX,
      });
      document.addEventListener('mousemove', this.drag);
      document.addEventListener('mouseup', this.stopDrag);
  };
  
  
  drag = (e) => {
    if (!this.state.isDragging) return;

    const deltaX = this.state.originalX - e.clientX;
    this.setState(prevState => {
        let newWidth = Math.max(100, Math.min(window.innerWidth - 50, prevState.sidebarWidth + deltaX));

        // Call the prop function to update the parent component
        this.props.setSidebarWidth(newWidth); // Assuming you pass a prop called setSidebarWidth

        return {
            sidebarWidth: newWidth,
            originalX: e.clientX,
        };
    });
};


  
  

  // Function to stop dragging
  stopDrag = () => {
      this.setState({
          isDragging: false,
      });
      document.removeEventListener('mousemove', this.drag);
      document.removeEventListener('mouseup', this.stopDrag);
  };

  // Ref for the draggable area
  draggableRef = React.createRef();

  render() {
      const { isOpen, bubbles, onClose } = this.props;
      const { sidebarWidth } = this.state;

      if (!isOpen) {
          return null;
      }

      return (
        <div style={{ ...styles.sidebar, width: `${sidebarWidth}px` }}>
              <div ref={this.draggableRef} style={styles.draggableArea} onMouseDown={this.startDrag}></div>
              <button onClick={onClose} style={styles.closeButton}>×</button>
              <div style={styles.bubbleContainer}>
                  {bubbles.map((bubble, index) => (
                      <div key={index} style={{ ...styles.bubble, top: `${index * 60}px` }}>
                          <div style={styles.bubbleHeader}>
                              Line {bubble.line}: {bubble.type}
                          </div>
                          <div style={styles.bubbleContent}>
                              {bubble.content}
                          </div>
                      </div>
                  ))}
              </div>
          </div>
      );
  }
}


const styles = {
    sidebar: {
        position: 'fixed',
        right: 0,
        top: 0,
        height: '100%',
        backgroundColor: '#f0f0f0',
        boxShadow: '-4px 0 10px rgba(0,0,0,0.1)',
        padding: '20px',
        boxSizing: 'border-box',
        display: 'flex',
        flexDirection: 'column',
        zIndex: 1000,
    },
    draggableArea: {
        position: 'absolute',
        left: 0,
        top: 0,
        width: '20px', // Adjust the width for the draggable area
        height: '100%',
        cursor: 'ew-resize',
        zIndex: 1010,
    },
    closeButton: {
        alignSelf: 'flex-end',
        background: 'none',
        border: 'none',
        fontSize: '24px',
        cursor: 'pointer',
    },
    bubbleContainer: {
        marginTop: '20px',
        position: 'relative',
        width: '100%',
        height: 'calc(100% - 40px)',
        overflowY: 'auto',
    },
    bubble: {
        background: '#ffffff',
        borderRadius: '10px',
        padding: '10px 20px',
        margin: '10px 0',
        boxShadow: '0 4px 6px rgba(0, 0, 0, 0.1)',
    },
};

export default IssueSideBar;
