package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Lend {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate lendingdate;
    private LocalDate returnDate;

    @ManyToOne
    private Book book;

    @ManyToOne
    private Users users;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Lend() {




    }

    public Lend(Long id, LocalDate lendingdate, LocalDate returnDate, Book book, Users users) {
        this.id = id;
        this.lendingdate = lendingdate;
        this.returnDate = returnDate;
        this.book = book;
        this.users = users;
    }

    public Lend(Long id, LocalDate lendingdate, LocalDate returnDate) {
        this.id = id;
        this.lendingdate = LocalDate.now();
        this.returnDate = LocalDate.now().plusDays(14);
    }

    public LocalDate getLendingdate() {
        return lendingdate;
    }

    public void setLendingdate(LocalDate lendingdate) {
        this.lendingdate = lendingdate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }
}
