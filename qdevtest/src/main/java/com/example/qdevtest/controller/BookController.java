package com.example.qdevtest.controller;

import com.example.qdevtest.model.Book;
import com.example.qdevtest.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book saveBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    @GetMapping("/title")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    @GetMapping("/author")
    public List<Book> searchByAuthor(@RequestParam String author) {
        return bookService.searchByAuthor(author);
    }

    @GetMapping("/genre")
    public List<Book> searchByGenre(@RequestParam String genre) {
        return bookService.searchByGenre(genre);
    }

    @GetMapping("/available/{bookId}")
    public int getAvailableCopies(@PathVariable Long bookId) {
        return bookService.getAvailableCopies(bookId);
    }

    @GetMapping("/top5")
    public List<Book> getTop5BorrowedBooks() {
        return bookService.getTop5BorrowedBooks();
    }
}
