package com.abdullah.BookStore.Model;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // ✅ FIXED: Auto-generate ID
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "ISBN cannot be blank")
    private String isbn;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    @Positive(message = "Price must be positive")
    private double price;

    private LocalDate publishdate;

    @ManyToOne
    @JoinColumn(name = "author_id")
    @JsonBackReference
    private Author author;

    public Book() {}

    public Book(Long id, String title, String isbn, String category, double price, LocalDate publishdate, Author author) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.category = category;
        this.price = price;
        this.publishdate = publishdate;
        this.author = author;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getPublishdate() { return publishdate; }
    public void setPublishdate(LocalDate publishdate) { this.publishdate = publishdate; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}
