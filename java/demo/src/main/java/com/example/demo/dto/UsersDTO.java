package com.example.demo.dto;

import com.example.demo.model.Comment;
import com.example.demo.model.Lend;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.OneToMany;

import java.util.List;

public record UsersDTO(Long id,String userName,String password,String tz,String firstName,String lastName, String phoneNumber,String mail,String status) {
}


