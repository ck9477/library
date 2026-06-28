package com.example.demo.dto;

import com.example.demo.model.Category;
import com.example.demo.model.Lend;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.List;

public record BookDTO(   Long id,String title, String author, String image, String aummary, int pageCount,   String CategoryName) {


}







