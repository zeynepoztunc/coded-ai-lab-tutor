package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="chat")
@RequiredArgsConstructor
@Getter
@Setter
public class Chat extends BaseModel implements Serializable {

    //msg history eksik
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "student_id")  // This is a column in the 'chat' table
    private Student student;


    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Message> messages;
}

