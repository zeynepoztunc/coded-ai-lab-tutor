package com.example.coded.controller;

import com.example.coded.exception.NotFoundException;
import com.example.coded.service.ChatService;
import com.example.coded.model.Chat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    @GetMapping
    public ResponseEntity<List<Chat>> getAllChats(){
        List<Chat> chats= chatService.listAllChats();
        return new ResponseEntity<>(chats, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Chat> getChatById(@PathVariable("id") Long id){
        try {
            Chat chat = chatService.findChatById(id);
            return new ResponseEntity<>(chat, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<Chat>(HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping
    public ResponseEntity<Chat> addChat(@RequestBody Chat chat){

        Chat newChat =chatService.addChat(chat);
        return new ResponseEntity<>(newChat, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Chat> updateChat(@RequestBody Chat chat){
        try{
            Chat newChat =chatService.updateChat(chat);
            return new ResponseEntity<>(newChat, HttpStatus.OK);
        }
        catch(NotFoundException ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteChat(@PathVariable("id") Long id){
        try {
            chatService.deleteChat(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}