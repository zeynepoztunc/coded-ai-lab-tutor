package com.example.coded.service;
import com.example.coded.model.Chat;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.ChatRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class ChatService {
    private final ChatRepository chatRepository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;

    @Autowired
    public ChatService(ChatRepository chatRepository,UniversityRepository universityRepository) {
        this.chatRepository = chatRepository;
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public Chat addChat(Chat chat){
        return chatRepository.save(chat);
    }
    public List<Chat> listAllChats(){
        return chatRepository.findAll();
    }

    public Chat updateChat(Chat chat){
        // Make sure the updatedStop object has a valid ID
        if (chat.getId() == null) {
            throw new IllegalArgumentException("Updated chat must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (chatRepository.existsById(chat.getId())) {
            return chatRepository.save(chat);
        } else {
            throw new NotFoundException("Chat with ID " + chat.getId() + " is not found.");
        }

    }
    public void deleteChat(Long id){
        Chat chat= chatRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Chat with given id is not found"));

        chatRepository.delete(chat);
    }
    public Chat findChatById(Long id){
        return (Chat) chatRepository.findById(id).orElseThrow(() -> new NotFoundException("Chat with given id is not found"));
    }

}