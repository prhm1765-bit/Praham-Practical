package com.example.qdevtest.service;

import com.example.qdevtest.model.Book;
import com.example.qdevtest.repository.BookRepo;
import com.example.qdevtest.repository.LoanRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepo bookRepository;
    private final LoanRepo loanRepository;

    public BookService(BookRepo bookRepository, LoanRepo loanRepository) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> searchByGenre(String genre) {
        return bookRepository.findByGenreContainingIgnoreCase(genre);
    }

    public int getAvailableCopies(Long bookId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        if (book == null) return 0;
        return book.getAvailableCopies();
    }

    public List<Book> getTop5BorrowedBooks() {
        List<Object[]> data = loanRepository.getBorrowCounts();
        List<Book> result = new ArrayList<>();
        int count = 0;
        for (Object[] row : data) {
            if (count >= 5) break;
            Long bookId = (Long) row[0];
            Book book = bookRepository.findById(bookId).orElse(null);
            if (book != null) {
                result.add(book);
                count++;
            }
        }
        return result;
    }
}
