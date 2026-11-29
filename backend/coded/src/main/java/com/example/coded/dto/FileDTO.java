package com.example.coded.dto;

public class FileDTO {
    private Long id;
    private String filename;
    private long size;

    // Constructor
    public FileDTO(Long id, String filename, long size) {
        this.id = id;
        this.filename = filename;
        this.size = size;
    }

    // Getters
}
