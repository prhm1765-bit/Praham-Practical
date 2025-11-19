package com.example.qdevtest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    @Size(min = 10, max = 13)
    @Column(unique = true, nullable = false)
    private String isbn;

    @NotBlank
    private String genre;

    @Min(1500)
    @Max(2100)
    private int publicationYear;

    @Min(0)
    private int totalCopies;

    private int availableCopies;

}

//Add a new book / Update book
//        {
//                "title": "Clean Code",
//                "author": "Robert C. Martin",
//                "isbn": "9780132350884",
//                "genre": "Programming",
//                "publicationYear": 2008,
//                "totalCopies": 10,
//                "availableCopies": 10
//                }
//
//POST/PUT http://localhost:8080/api/books
//
//Search books by title
//GET /api/books/title?title=Clean Code
//
//Search books by title
//GET /api/books/title?title=Clean Code
//
//Search books by author
//URL: GET /api/books/author?author=Robert
//
//Search books by genre
//URL: GET /api/books/genre?genre=Programming
//
//Check available copies of a book
//URL: GET /api/books/available/{bookId}
//
//Get top 5 most borrowed books
//URL: GET /api/books/top5
//
//
//B. Member Management
//
//Register a new member
//
//{
//    "name": "John Doe",
//        "email": "john@example.com",
//        "membershipDate": "2025-11-19"
//}
//
//
//POST http://localhost:8080/api/members
//
//Search members by name
//GET http://localhost:8080/api/members/name?name=John
//
//Search members by email
//GET http://localhost:8080/api/members/email?email=john@example.com
//
//C. Lending
//
//Issue a book to a member
//
//        (No body, just query parameters)
//
//
//POST http://localhost:8080/api/loans/issue?bookId=1&memberId=1
//
//Return a book
//
//        (No body)
//
//
//POST http://localhost:8080/api/loans/return/1
//
//        1 is the loan ID
//
//Get member loan history by ID
//GET http://localhost:8080/api/loans/history/1
//
//Get member loan history by email
//GET http://localhost:8080/api/loans/history/email?email=john@example.com
//
//Get overdue loans
//GET http://localhost:8080/api/loans/overdue
//
//        D. Reporting (read-only)
//
//Top 5 most borrowed books
//GET http://localhost:8080/api/books/top5
//
//Member loan history by member ID
//GET http://localhost:8080/api/loans/history/1
//
//Member loan history by email
//GET http://localhost:8080/api/loans/history/email?email=john@example.com
//
//Overdue loans
//GET http://localhost:8080/api/loans/overdue