package com.example.campus.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class BookIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private LocalDate dueDate;
    private boolean returned;

    @ManyToOne
    @JoinColumn(name = "book_id") // Foreign key column
    private Book book;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}
