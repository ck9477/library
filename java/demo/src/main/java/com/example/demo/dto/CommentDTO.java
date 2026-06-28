package com.example.demo.dto;

import com.example.demo.model.Book;
import com.example.demo.model.Users;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

public record CommentDTO(Long id,String content,LocalDate date,Long bookid,String UserName) {
}


