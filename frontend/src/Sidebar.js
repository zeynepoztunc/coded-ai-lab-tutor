import React, { useState, useEffect } from "react";
import "./Sidebar.css";
import {DeleteOutlined, EditOutlined, MoreOutlined, PlusCircleOutlined, StarOutlined} from "@ant-design/icons";
import { Tooltip, Menu, Modal, Input, Rate, Result } from 'antd';
import {useNavigate} from "react-router-dom";

const Sidebar = ({ chats, setChats, student_id, currentChatId, lab_id }) => {
  const navigate = useNavigate();
  const [activeChatId, setActiveChatId] = useState(currentChatId);
  const [isModalVisible, setIsModalVisible] = useState(false);
  const [newChatName, setNewChatName] = useState('');
  const [chatIdBeingRenamed, setChatIdBeingRenamed] = useState(null);
  const [currentChatTitle, setCurrentChatTitle] = useState('');
  const [isDeleteModalVisible, setIsDeleteModalVisible] = useState(false);
  const [chatIdToDelete, setChatIdToDelete] = useState(null);
  const [chatTitleToDelete, setChatTitleToDelete] = useState('');

  const [isEvaluateModalVisible, setIsEvaluateModalVisible] = useState(false);
  const [evaluationData, setEvaluationData] = useState({
      rating: 0,
      comments: ''
  });
  const [chatIdToEvaluate, setChatIdToEvaluate] = useState(null);
  const [chatTitleToEvaluate, setChatTitleToEvaluate] = useState('');

  const [evaluationSuccess, setEvaluationSuccess] = useState(false);





const menu = (chatId) => {
  const chat = chats.find(c => c.id === chatId);

  return (
    <Menu className="custom-menu">
      <Menu.Item
        key="rename"
        className="custom-menu-item"
        icon={<EditOutlined style={{ color: 'white' }} />}
        onClick={() => showRenameModal(chatId, chat ? chat.chat_title : '')}
      >
        Rename
      </Menu.Item>
      <Menu.Item
        key="delete"
        className="custom-menu-item"
        icon={<DeleteOutlined style={{ color: 'white' }} />}
        onClick={() => showDeleteModal(chatId, chat ? chat.chat_title : '')}
      >
        Delete
      </Menu.Item>
      <Menu.Item
        key="evaluate"
        className="custom-menu-item"
        icon={<StarOutlined style={{ color: 'white' }} />}
        onClick={() => showEvaluateModal(chatId, chat ? chat.chat_title : '')}
      >
        Evaluate Chat
      </Menu.Item>
    </Menu>
  );
};


  useEffect(() => {
    applyTextGradient("sidebar-title", [
      "#2B0AFF",
      "#C307F9",
      "#EA38C1",
      "#FF8CAF",
      "#FB8F8B",
    ]);
  }, []);

  const showRenameModal = (chatId, currentName) => {
    setChatIdBeingRenamed(chatId);
    setNewChatName(currentName);
    setCurrentChatTitle(currentName);
    setIsModalVisible(true);
  };

    const showDeleteModal = (chatId, chat_title_to_delete) => {
    setChatIdToDelete(chatId);
    setChatTitleToDelete(chat_title_to_delete);
    setIsDeleteModalVisible(true);
  };


  const handleCancel = () => {
    setIsModalVisible(false);
  };

  const handleDeleteCancel = () => {
  setIsDeleteModalVisible(false);
};

  const showEvaluateModal = (chatId, chat_title_to_evaluate) => {
    setChatIdToEvaluate(chatId);
    setChatTitleToEvaluate(chat_title_to_evaluate);
    setIsEvaluateModalVisible(true);
};

const handleEvaluateCancel = () => {
    if (evaluationSuccess) {
        setEvaluationSuccess(false);
    }
    setIsEvaluateModalVisible(false);
};

const closeModalAndReset = () => {
    setIsEvaluateModalVisible(false);
    setEvaluationSuccess(false);
};


const handleEvaluateSubmit = async () => {
    if (!chatIdToEvaluate) {
        alert("No chat selected for evaluation");
        return;
    }

    try {
        const url = `http://localhost:8000/chats/${chatIdToEvaluate}/evaluate?rating=${evaluationData.rating}&comments=${evaluationData.comments}`;
        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        const result = await response.json();
        if (!response.ok) {
            // Handle non-200 HTTP responses
            const errorMessage = result.detail || result.message || JSON.stringify(result);
            throw new Error(`Failed to submit evaluation: ${errorMessage}`);
        }

        console.log('Evaluation submitted:', result);
        setEvaluationData({ rating: 0, comments: '' });
        setEvaluationSuccess(true);

    } catch (error) {
        console.error('Error submitting evaluation:', error);
        alert(`Error submitting evaluation. Please try again later. ${error.message}`);
    }
};




const handleRatingChange = (value) => {
    setEvaluationData(prevState => ({
        ...prevState,
        rating: value
    }));
};

const handleCommentsChange = (event) => {
    const { value } = event.target;
    setEvaluationData(prevState => ({
        ...prevState,
        comments: value
    }));
};


  function applyTextGradient(className, colors) {
    var elements = document.getElementsByClassName(className);
    Array.from(elements).forEach((element) => {
      element.style.background = `linear-gradient(to right, ${colors.join(", ")})`;
      element.style.webkitBackgroundClip = "text";
      element.style.color = "transparent";
      element.style.display = "inline-block";
    });
  }


  const fetchChats = async () => {
      try {
        const response = await fetch(`http://localhost:8000/chats/active/${student_id}/details`);
        if (!response.ok) { // noinspection ExceptionCaughtLocallyJS
          throw new Error('Failed to fetch chats');
        }
        let data = await response.json();

        setChats(data);
        return data;

      } catch (error) {
        console.error("Error fetching chats:", error);
      }
    };
  

  const startNewChat = async () => {
    const chatData = {
      added_by: "user",
      student_id: student_id,
    };

    try {
      const response = await fetch('http://localhost:8000/chats/add', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(chatData),
      });

      if (!response.ok) {
        throw new Error(`Failed to create a new chat: ${response.statusText}`);
      }

      const data = await fetchChats();
       currentChatId = data[0].id;
       setActiveChatId(currentChatId);
       navigate(`/labs/${lab_id}/chats/${currentChatId}`);
    } catch (error) {
      console.error("Error creating new chat:", error);
    }
  };

  const handleDeleteClick = async () => {
  if (!chatIdToDelete) return;
  try {
    const response_delete = await fetch(`http://localhost:8000/chats/${chatIdToDelete}/deactivate`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ chat_id: chatIdToDelete })
    });
    if (!response_delete.ok) throw new Error('Failed to delete chat');

    const updatedChats = chats.filter(chat => chat.id !== chatIdToDelete);
    setChats(updatedChats);

    const index = chats.findIndex(chat => chat.id === chatIdToDelete);
    const newActiveChat = updatedChats[index] || updatedChats[index - 1] || null;

    if (newActiveChat) {
      setActiveChatId(newActiveChat.id);
      navigate(`/labs/${lab_id}/chats/${newActiveChat.id}`);
    } else {
      setActiveChatId(null);
      navigate(`/labs/${lab_id}/users/${student_id}`);
    }

    setIsDeleteModalVisible(false);
    fetchChats();

  } catch (error) {
    console.error("Error while deleting chat:", error);
  }
};

const handleChatClick = (chatId) => {
   setActiveChatId(chatId);
   chats = fetchChats();
   navigate(`/labs/${lab_id}/chats/${chatId}`);
};

const handleRenameClick = async () => {
  try {
    const response = await fetch(`http://localhost:8000/chats/title/edit`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        chat_id: chatIdBeingRenamed,
        new_chat_title: newChatName.trim()
      })
    });

    if (!response.ok) throw new Error('Failed to rename chat');

    const updatedChats = chats.map(chat =>
      chats.id === chatIdBeingRenamed ? { ...chats, chat_title: newChatName.trim() } : chat
    );
    setChats(updatedChats);
    fetchChats();
    setIsModalVisible(false);

  } catch (error) {
    console.error('Error renaming chat:', error);
  }
};


  return (
    <div id="mySidebar" className="sidebar">
      <div className="sidebar-section">
        <div className="sidebar-title-container">
          <button className="new-chat-button" onClick={startNewChat}>
            <PlusCircleOutlined/>
            Start a New Chat
          </button>
          <h2 className="sidebar-title">Chats</h2>
        </div>
        <div className="chat-list-container">
          {chats.map((chat) => (
              <div
                  key={chat.id}
                  className={`chat-list-item ${activeChatId === chat.id ? 'active' : ''}`}
                  onClick={() => handleChatClick(chat.id)}
              >
                <span className="chat-title-text">{chat.chat_title}</span>
                <Tooltip
                  placement="rightTop"
                  title={menu(chat.id)}
                  trigger="click"
                >
                <MoreOutlined className="menu-icon" />
              </Tooltip>
              </div>
          ))}
        </div>
      </div>
      <Modal
            title={`Rename Chat: ${currentChatTitle}`}
            open={isModalVisible}
            onOk={handleRenameClick}
            onCancel={handleCancel}
        >
            <Input
                placeholder="Enter new chat title... "
                value={newChatName}
                onChange={e => setNewChatName(e.target.value)}
            />
        </Modal>
        <Modal
      title="Confirm Chat Deletion"
      open={isDeleteModalVisible}
      onOk={handleDeleteClick}
      onCancel={handleDeleteCancel}
      okText="Yes"
      cancelText="No"
    >
          <p>Are you sure you want to delete this chat with title <strong>{chatTitleToDelete}</strong>?</p>
    </Modal>
    <Modal
    title={evaluationSuccess ? "Evaluation Success" : `Evaluate Chat: ${chatTitleToEvaluate}`}
    visible={isEvaluateModalVisible}
    onOk={evaluationSuccess ? closeModalAndReset : handleEvaluateSubmit}
    onCancel={closeModalAndReset}
    okText={evaluationSuccess ? "Close" : "Submit Evaluation"}
    cancelText={evaluationSuccess ? null : "Cancel"}
>
    {evaluationSuccess ? (
        <Result
            status="success"
            title="Successfully Submitted Your Evaluation!"
            subTitle="Thank you for providing your feedback."
        />
    ) : (
        <div>
            <div style={{ marginBottom: 16 }}>
                <div> General Rating:</div>
                <Rate onChange={handleRatingChange} value={evaluationData.rating} />
            </div>
            <div>
                <div>Your Comments:</div>
                <Input.TextArea
                    rows={4}
                    onChange={handleCommentsChange}
                    value={evaluationData.comments}
                />
            </div>
        </div>
    )}
</Modal>


    </div>
  );
};

export default Sidebar;
