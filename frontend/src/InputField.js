import React, { useState, useEffect, useRef } from 'react';
import TextField from '@mui/material/TextField';
import Button from '@mui/material/Button';
import SendIcon from '@mui/icons-material/Send';
import './Chatbot.css';

const InputField = ({ onSendMessage }) => {
  const [input, setInput] = useState('');
  const inputRef = useRef(null);

  useEffect(() => {
    inputRef.current.focus();
  }, []);

  const handleSubmit = (event) => {
    event.preventDefault();
    if (input.trim()) {
      onSendMessage(input);
      setInput('');
    }
  };

  return (
    <form className="input-form" onSubmit={handleSubmit}>
      <TextField
        fullWidth
        variant="outlined"
        value={input}
        onChange={(e) => setInput(e.target.value)}
        placeholder="Type a message..."
        aria-label="Type your message here"
        ref={inputRef}
        InputProps={{
          endAdornment: (
            <Button
              variant="contained"
              color="primary"
              aria-label="Send message"
              disabled={!input.trim()}
              onClick={handleSubmit}
            >
              <SendIcon />
            </Button>
          ),
        }}
      />
    </form>
  );
};

export default InputField;
