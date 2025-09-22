package com.example.campus.repository;

import com.example.campus.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    // Fetch all books issued to a student and not yet returned
    List<BookIssue> findByStudentIdAndReturnedFalse(Long studentId);

    // Optional: check if a book is already issued
    boolean existsByBookIdAndReturnedFalse(Long bookId);

    // Fetch all books issued to a student, including returned ones (optional)
    List<BookIssue> findByStudentId(Long studentId);
}
