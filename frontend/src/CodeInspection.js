import React, { useState, useEffect } from "react";
import NavBar from "./NavBar";
import { Prism as SyntaxHighlighter } from "react-syntax-highlighter";
import { dark, prism } from "react-syntax-highlighter/dist/esm/styles/prism";
import pythonCode from "./exampleCode.py";
import ReactTooltip from "react-tooltip";
import { SonarQubeIssue } from "./SonarQubeIssue";
import Bubble from "./Bubble";
import "./Bubble.css";
import CommentBubbles from "./CommentBubbles";

const CodeInspection = () => {
  const [enrollButtonHovered, setEnrollButtonHovered] = useState(false);
  const [buttonHovered, setButtonHovered] = useState(false);
  const [initialBorderStyle, setInitialBorderStyle] = useState(
    "1px solid rgba(0, 0, 0, 0.125)"
  );
  const [studentCode, setStudentCode] = useState("");
  const [selectedLine, setSelectedLine] = useState(null);
  const [hoveredLine, setHoveredLine] = useState(null);
  const [bubbles, setBubbles] = useState([]);
  const [activeIssues, setActiveIssues] = useState([]);
  const [selectedActiveBubble, setSelectedActiveBubble] = useState(null);
  const [isDarkMode, setDarkMode] = useState(false);
  const [selectedBubbleId, setSelectedBubbleId] = useState(null);
  const [sidebarWidth, setSidebarWidth] = useState(0); // Start with the default sidebar width
  const [explanation, setExplanation] = useState("");
  const [commentBubble, setCommentBubbles] = useState([]);
  const [downloadButtonHovered, setDownloadButtonHovered] = useState(false);
  const [isInputBubbleVisible, setInputBubbleVisible] = useState(false);
  const [inputContent, setInputContent] = useState("");
  const [fetchedStudentCode, setFetchedStudentCode] = useState(true);
  const [fileName, setFileName] = useState(null);
  const [key, setKey] = useState(null);

  const codeLines = studentCode.split("\n");
  const toggleSwitch = () => {
    setDarkMode(!isDarkMode);
  };

  const getLineStyle = (isLineHovered, isDarkMode, selectedActiveBubble) => {
    // Default styles for dark mode or light mode
    let style = isDarkMode
      ? {
          background: "#333333",
          color: "#dddddd",
          boxShadow: "none",
          borderRadius: "0px",
          borderWidth: "3px",
          borderColor: "#aaaaaa",
        }
      : {
          background: "#ffffff",
          color: "#a50bf6",
          boxShadow: "0px 0px 8px 7px rgba(0, 0, 0, 0.2)",
          borderRadius: "0px",
          borderWidth: "3px",
          borderColor: "#a50bf6",
        };

    // Modify styles if the line is hovered
    if (isLineHovered) {
      style = {
        ...style,
        background: isDarkMode
          ? "linear-gradient(to right, #555, #777, #999)"
          : "linear-gradient(to right, #FFB6C1, #FFC0CB, #FF69B4)",
        color: isDarkMode ? "#ffffff" : "#000000",
        borderColor: isDarkMode ? "#ffffff" : "#FF69B4",
      };
    }
    if (selectedActiveBubble.lineNumber) {
      // Apply glowing effect for active issue lines
      style = {
        ...style,
        background: isDarkMode
          ? "linear-gradient(to right, #555, #777, #999)"
          : "linear-gradient(to right, #FFB6C1, #FFC0CB, #FF69B4)",
        color: isDarkMode ? "#ffffff" : "#000000",
        borderColor: isDarkMode ? "#ffffff" : "#FF69B4",
      };
    }
    return style;
  };

  const customLineProps = (lineNumber) => {
    const isLineHovered = lineNumber === hoveredLine;

    // Initialize the base style object
    let style = {
      cursor: isLineHovered ? "pointer" : "initial", // Change cursor on hover
    };

    if (isLineHovered) {
      // Apply glowing effect for active issue lines
      style = {
        ...style,
        background: isDarkMode
          ? "linear-gradient(to right, #555, #777, #999)"
          : "linear-gradient(to right, #FFB6C1, #FFC0CB, #FF69B4)",
        color: isDarkMode ? "#ffffff" : "#000000",
        borderColor: isDarkMode ? "#ffffff" : "#FF69B4",
      };
    }
    activeIssues.forEach((issue) => {
      if (issue.lineNumber === lineNumber) {
        // Apply glowing effect for active issue lines
        style = {
          ...style,
          background: isDarkMode
            ? "linear-gradient(to right, #555, #777, #999)"
            : "linear-gradient(to right, #FFB6C1, #FFC0CB, #FF69B4)",
          color: isDarkMode ? "#ffffff" : "#000000",
          borderColor: isDarkMode ? "#ffffff" : "#FF69B4",
        };
      }
    });

    return {
      style,
      onMouseEnter: () => setHoveredLine(lineNumber),
      onMouseLeave: () => setHoveredLine(null),
      onClick: () => handleLineClick(lineNumber, explanation),
    };
  };

  useEffect(() => {
    applyTextGradient("headerText", ["#2B0AFF", "#C307F9"]);
  }, []);

  /*
  useEffect(() => {
    fetch(pythonCode)
      .then((response) => response.text())
      .then((text) => setStudentCode(text));
  }, []);
*/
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
  const switchStyle = {
    container: {
      display: "flex",
      alignItems: "center",
      justifyContent: isDarkMode ? "flex-start" : "flex-end",
      width: "100px", // Adjust width as necessary
      height: "40px", // Adjust height as necessary
      background: isDarkMode
        ? `linear-gradient(to right, #C307F9, #EA38C1, #FB8F8B)`
        : "#bbbbbb",
      borderRadius: "20px",
      padding: "5px",
      transition: "background-color 0.3s",
      cursor: "pointer",
      position: "relative", // Added for absolute positioning of the label
      fontSize: "12px",
      marginLeft: "220px", // Adjust font size as necessary
    },
    toggle: {
      width: "30px", // Adjust knob size as necessary
      height: "30px", // Adjust knob size as necessary
      background: "#ffffff",
      borderRadius: "50%",
      position: "absolute",
      transition: "left 0.3s",
      left: isDarkMode ? "60px" : "10px", // Adjust left position as necessary
    },
    label: {
      position: "absolute",
      color: "#ffffff",
      fontWeight: "bold",
    },
    labelOn: {
      left: "10px", // Adjust label position as necessary
    },
    labelOff: {
      right: "10px", // Adjust label position as necessary
    },
  };
  const containerStyles = {
    backgroundColor: isDarkMode ? "#121212" : "#FFFFFF", // #FFFFFF is just an example for light mode
    color: isDarkMode ? "#FFFFFF" : "#000000", // You might want to change the text color as well
    transition: "background-color 0.3s ease", // Smooth transition for color change
    // ... any other styles you want to apply globally
  };

  const handleLineClick = (lineNumber, explanation) => {
    // Find if there's already a comment for this line
    const existingComment = commentBubble.find(
      (comment) => comment.lineNumber === lineNumber
    );

    if (!existingComment) {
      setCommentBubbles((prevComments) => [
        ...prevComments,
        {
          id: prevComments.length + 1,
          lineNumber: lineNumber,
          codeContent: studentCode.split("\n")[lineNumber - 1], // Assuming lineNumber starts at 1
          comment: "",
          codeFileKey: localStorage.getItem("key")
        },
      ]);
      console.log("added new bubble");
    }
  };

  // Helper function to find the line number from a DOM node
  function getLineNumber(node) {
    while (node && !node.dataset.lineNumber) {
      node = node.parentNode;
    }
    return node ? parseInt(node.dataset.lineNumber, 10) : undefined;
  }

  const mainContentWidth = `calc(100% - ${sidebarWidth}px)`;

  const handleBubbleClick = (id) => {
    const clickedBubble = bubbles.find((bubble) => bubble.id === id);
    if (clickedBubble) {
      setSelectedActiveBubble({
        lineNumber: clickedBubble.lineNumber,
      });
      setActiveIssues(...activeIssues, {
        lineNumber: clickedBubble.lineNumber,
      });
      setSelectedBubbleId(id); // Keep track of the selected bubble
      console.log("theactiveisser ");
      for (let i = 0; i < activeIssues.length; i++) {
        console.log(activeIssues[i].lineNumber);
      }
      console.log(clickedBubble.lineNumber);
    } else {
      // If for some reason the bubble isn't found, clear the active issue
      setSelectedActiveBubble(null);
    }
    console.log("clciked on bubble");
    console.log(clickedBubble.lineNumber);
  };

  const handleCloseBubble = (id) => {
    // Close bubble logic here
    setBubbles(bubbles.filter((bubble) => bubble.id !== id));
    if (selectedBubbleId === id) {
      setSelectedBubbleId(null); // Deselect bubble if it's being closed
    }
  };

  function getFileNameFromPath(path) {
    // Check if the path is null or empty
    if (!path) {
      return path; // or throw an Error if needed
    }

    // Find the last index of the slash
    const lastSlashIndex = path.lastIndexOf("/");

    // Check if the slash was found and is not at the end of the string
    if (lastSlashIndex !== -1 && lastSlashIndex !== path.length - 1) {
      return path.substring(lastSlashIndex + 1);
    }

    return path; // Return the original path if no slash was found or it was at the end
  }

  useEffect(() => {
    //getFileFromS3(String key);
    const fetchStudentCode = async () => {
      //buranin mantigini kontrol et yeni folder mantigi farkli cunku
      const jwtToken = localStorage.getItem("jwtToken");
      const fileName = localStorage.getItem("userFile");

      const newname = localStorage.getItem("userFile").replace(/"/g, ""); // Remove quotes if present

      const s3Key = localStorage.getItem("key");
      console.log("The key taken from localstorage ", key);
      /*
      const encodedFileName = newname
        .split("/")
        .map((part) => encodeURIComponent(part))
        .join("/");*/
      //setFileName(getFileNameFromPath(encodedFileName));
      //setKey(encodedFileName);
      try {
        const response = await fetch(`http://localhost:8080/api/listZipContents?zipPath=${encodeURIComponent(s3Key)}&labId=${localStorage.getItem("labId")}`);
        if (!response.ok) {
            throw new Error('Network response was not ok');
        }
        const data = await response.json();
        console.log(data);
        //setZipContents(data);
    } catch (error) {
        console.log('Failed to fetch: ' + error.message);
    }
    };
    if (fetchStudentCode) {
      fetchStudentCode();
    }
  }, []);

  /*
  
  const handleCommentSubmit = (lineNumber, updatedComment) => {
    // Update comments
    const updatedComments = commentBubble.map((comment) => {
      if (comment.lineNumber === lineNumber) {
        return { ...comment, comment: updatedComment };
      }
      return comment;
    });
    setCommentBubbles(updatedComments);
      setActiveIssues(prevIssues => [
        ...prevIssues,
        { lineNumber: lineNumber }
      ]);
    
      activeIssues.forEach(issue => {
        console.log("Active Issue at Line:", issue.lineNumber);
        // Additional logic here if necessary
      });
    console.log("Submitted");
  };*/

  const handleDeleteComment = async (lineOfCode, id) => {
    // Filter out the comment with the specified ID

    //const { lineNumber, comment} = commentData;
    const uploadedLabId = localStorage.getItem("labId");
    //const uploadedLabId = 1;

    const commentedOn = localStorage.getItem("schoolId");
    //const commentedOn = 21903976;

    //const whoCommented = localStorage.getItem("userId");
    //const whoCommented = 2303845768;
    const whoCommented = localStorage.getItem("userId");
    const labId = localStorage.getItem("labId");

    const codeFileKey = localStorage.getItem("key");
    const jwtToken = localStorage.getItem("jwtToken");
    console.log("uploadedlabid");
    console.log(uploadedLabId);
    console.log("labId", labId);

    console.log("commentedOn");
    console.log(commentedOn);

    console.log("whoCommented");
    console.log(whoCommented);

    console.log("codeFileKey");
    console.log(key);

    console.log("lineOfCode");
    console.log(lineOfCode);
    console.log("jwtToken");
    console.log(jwtToken);

    const newname = localStorage.getItem("userFile").replace(/"/g, ""); // Remove quotes if present
    console.log("after removing");
    console.log(newname);
    const encodedFileName = newname
      .split("/")
      .map((part) => encodeURIComponent(part))
      .join("/");
    try {
      const response = await fetch(
        `http://localhost:8080/codefeedback/deletecodefeedback?lineofcode=${lineOfCode}&commentedon=${commentedOn}&whoCommented=${whoCommented}&codefilekey=${encodedFileName}`,
        {
          method: "DELETE",
          headers: {
            Authorization: `Bearer ${jwtToken}`,
          },
        }
      );

      if (!response.ok) {
        throw new Error(
          "Failed to delete code feedback: " + (await response.text())
        );
      }

      console.log("Code feedback deleted successfully");
      // Optionally update local state to reflect the deletion
    } catch (error) {
      console.error("Error during deletion:", error);
    }

    const updatedComments = commentBubble.filter(
      (comment) => comment.id !== id
    );
    setCommentBubbles(updatedComments); // Update state with the filtered comments
  };

  const handleCommentSubmit = async (comment, lineNumber) => {
    //const { lineNumber, comment} = commentData;
    const uploadedLabId = localStorage.getItem("labId");
    //const uploadedLabId = 1;

    const commentedOn = localStorage.getItem("schoolId");
    //const commentedOn = 21903976;

    //const whoCommented = localStorage.getItem("userId");
    //const whoCommented = 2303845768;
    const whoCommented = localStorage.getItem("userId");
    const labId = localStorage.getItem("labId");

    const codeFileKey = localStorage.getItem("key");
    const lineOfCode = lineNumber;
    const jwtToken = localStorage.getItem("jwtToken");
    console.log("uploadedlabid");
    console.log(uploadedLabId);
    console.log("labId", labId);

    console.log("commentedOn");
    console.log(commentedOn);

    console.log("whoCommented");
    console.log(whoCommented);

    console.log("codeFileKey");
    console.log(key);

    console.log("lineOfCode");
    console.log(lineNumber);
    console.log("jwtToken");
    console.log(jwtToken);

    console.log("comment");
    console.log(comment);
    const newname = localStorage.getItem("userFile").replace(/"/g, ""); // Remove quotes if present
    console.log("after removing");
    console.log(newname);
    const encodedFileName = newname
      .split("/")
      .map((part) => encodeURIComponent(part))
      .join("/");

    const response = await fetch(
      `http://localhost:8080/codefeedback/addcodefeedback?lineofcode=${lineNumber}&whocommented=${whoCommented}&commentedOn=${commentedOn}&codefilekey=${encodedFileName}&comment=${encodeURIComponent(comment)}&labid=${uploadedLabId}`,
      {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${jwtToken}`,
        },
      }
    );
    if (!response.ok) {
      console.error("Failed to send inspection", await response.text());
      // Handle errors here
    } else {
      console.log("Inspection sent successfully");
      console.log(response);

      console.log(response.data);
      // Optionally update local state to reflect the new comment
    }
  };

  const handleFileDownload = async () => {
    const jwtToken = localStorage.getItem("jwtToken");
    const newname = localStorage.getItem("userFile").replace(/"/g, ""); // Remove quotes if present
    console.log("after removing");
    console.log(newname);
    const encodedFileName = newname
      .split("/")
      .map((part) => encodeURIComponent(part))
      .join("/");
    try {
      const response = await fetch(
        `http://localhost:8080/api/downloadtolocal?key=${encodedFileName}`,
        {
          method: "GET",
          headers: {
            Authorization: `Bearer ${jwtToken}`,
          },
        }
      );
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }
      const blob = await response.blob();
      const downloadUrl = window.URL.createObjectURL(blob);
      const a = document.createElement("a");
      a.href = downloadUrl;
      // Optionally set a filename here
      a.download = newname.split("/").pop(); // This will download the file with the last part of the path as filename
      document.body.appendChild(a);
      a.click();
      a.remove();
      window.URL.revokeObjectURL(downloadUrl);
    } catch (e) {
      console.log(e);
    }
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
        <NavBar isDarkMode={isDarkMode} activeSection="dashboard" />
        <section className="py-5 mt-5">
          <div className="container py-5">
            <div className="row">
              <div className="col-md-8 col-xl-6 text-center mx-auto">
                <h2 className="display-6 fw-bold mb-4">Code Inspection</h2>
              </div>
            </div>
            <div className="col-md-8 col-xl-6 text-center mx-auto">
              <h2 className="display-6 fw-bold mb-4" />
              <div className="d-flex align-items-center justify-content-start">
                <h2 className="display-10 fw-bold mb-1">Dark Mode</h2>
                <div style={switchStyle.container} onClick={toggleSwitch}>
                  <div
                    style={{
                      ...switchStyle.label,
                      ...(isDarkMode
                        ? switchStyle.labelOn
                        : switchStyle.labelOff),
                    }}
                  >
                    {isDarkMode ? "Dark" : "Light"}
                  </div>
                  <div style={switchStyle.toggle} />
                </div>
              </div>

              <p>
                <br />
                {fileName} &nbsp; &nbsp; &nbsp;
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
              </p>

              <div />
            </div>

            <div className={isDarkMode ? "dark-mode" : "light-mode"}>
              <div
                className="code-explanation-container"
                style={{ width: mainContentWidth }}
              >
                <div>
                  <SyntaxHighlighter
                    /*onMouseUp={handleMouseUp}*/
                    language="python"
                    style={isDarkMode ? dark : prism} // Set the style based on isDarkMode
                    wrapLines={true}
                    showLineNumbers={true}
                    lineProps={(lineNumber) => customLineProps(lineNumber)}
                  >
                    {studentCode}
                  </SyntaxHighlighter>
                </div>
              </div>
              <div
                className={`comment-bubbles-sidebar ${
                  isDarkMode ? "dark" : ""
                }`}
              >
                {commentBubble.map((comment, index) => (
                  <CommentBubbles
                    key={comment.id}
                    lineNumber={comment.lineNumber}
                    codeContent={comment.codeContent}
                    initialComment={comment.comment}
                    codeFileKey={comment.codeFileKey}
                    onSubmit={(updatedComment) =>
                      handleCommentSubmit(updatedComment, comment.lineNumber)
                    }
                    studentId={localStorage.getItem("studentId")}
                    userId={localStorage.getItem("userId")}
                    isDarkMode={isDarkMode}
                    isSelected={commentBubble.id === selectedBubbleId}
                    onDelete={() => handleDeleteComment(comment.lineNumber, comment.id)}
                    />
                ))}
              </div>
            </div>
          </div>
        </section>
      </div>
    </>
  );
};

export default CodeInspection;
