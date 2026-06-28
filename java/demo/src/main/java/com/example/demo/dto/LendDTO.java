package com.example.demo.dto;

import com.example.demo.model.Book;
import com.example.demo.model.Users;

import java.time.LocalDate;

public record LendDTO(Long id, LocalDate lendingdate, LocalDate returnDate, String bookName,Long userId) {
}
