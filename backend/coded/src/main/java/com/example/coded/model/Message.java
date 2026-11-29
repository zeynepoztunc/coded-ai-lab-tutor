package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name="message")
@RequiredArgsConstructor
@Getter
@Setter
public class Message extends BaseModel implements Serializable {

    @Column(name = "body",nullable = true)
    private String body;

    @Column(name = "update_date", nullable = false)
    private LocalDateTime updateDate;

    @Column(name = "is_initial", nullable = false)
    private boolean isInitial = true;

    @Column(name = "completion_duration", nullable = false)
    private String completionDuration;

    @Column(name = "tokens", nullable = true)
    private Integer tokens;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "chat_id")  // This is a column in the 'chat' table
    private Chat chat;

}

