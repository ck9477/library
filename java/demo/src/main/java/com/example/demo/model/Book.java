package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private  String title;
    private  String author;
    private  String image;
    private String aummary;
    private int pageCount;

    @ManyToOne
    private Category category;
    @JsonIgnore
    @OneToMany(mappedBy = "book")
    private List<Lend> lendList;
    @JsonIgnore
    @OneToMany(mappedBy = "book")

    private List<Comment> commentList;
    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getAummary() {
        return aummary;
    }

    public void setAummary(String aummary) {
        this.aummary = aummary;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public Book() {
    }

    public Book(Long id, String title, String author, String image, String aummary, int pageCount, Category category, List<Lend> lendList, List<Comment> commentList) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.image = image;
        this.aummary = aummary;
        this.pageCount = pageCount;
        this.category = category;
        this.lendList = lendList;
        this.commentList = commentList;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Lend> getLendList() {
        return lendList;
    }

    public void setLendList(List<Lend> lendList) {
        this.lendList = lendList;
    }

    public List<Comment> getCommentList() {
        return commentList;
    }

    public void setCommentList(List<Comment> commentList) {
        this.commentList = commentList;
    }
}
