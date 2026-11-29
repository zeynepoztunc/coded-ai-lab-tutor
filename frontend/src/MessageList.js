import React from 'react';
import List from '@mui/material/List';
import ListItem from '@mui/material/ListItem';
import ListItemText from '@mui/material/ListItemText';
import Paper from '@mui/material/Paper';
import './Chatbot.css';

const MessageList = ({ messages }) => {
  const formatDate = (timestamp) => {
    return new Date(timestamp).toLocaleTimeString();
  };

  return (
    <Paper elevation={3} className="message-list">
      <List>
        {messages.map((message) => (
          <ListItem key={message.id} alignItems="flex-start">
            <ListItemText
              primary={message.text}
              secondary={formatDate(message.timestamp)}
              style={{ textAlign: message.sender === 'bot' ? 'left' : 'right' }}
            />
          </ListItem>
        ))}
      </List>
    </Paper>
  );
};

export default MessageList;
