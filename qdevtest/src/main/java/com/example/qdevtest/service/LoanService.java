package com.example.qdevtest.service;

import com.example.qdevtest.model.Book;
import com.example.qdevtest.model.Loan;
import com.example.qdevtest.model.Member;
import com.example.qdevtest.repository.BookRepo;
import com.example.qdevtest.repository.LoanRepo;
import com.example.qdevtest.repository.MemberRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepo loanRepository;
    private final BookRepo bookRepository;
    private final MemberRepo memberRepository;

    public LoanService(LoanRepo loanRepository, BookRepo bookRepository, MemberRepo memberRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public Loan issue(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        if (book == null || book.getAvailableCopies() <= 0) return null;

        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return null;

        Loan existing = loanRepository.findActiveLoan(bookId, memberId);
        if (existing != null) return null;

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14));

        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElse(null);
        if (loan == null || loan.getReturnDate() != null) return loan;

        loan.setReturnDate(LocalDate.now());

        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return loanRepository.save(loan);
    }

    public List<Loan> getOverdue() {
        return loanRepository.findOverdue(LocalDate.now());
    }

    public List<Loan> getLoanHistory(Long memberId) {
        return loanRepository.findByMemberId(memberId);
    }

    public List<Loan> getLoanHistoryByEmail(String email) {
        return loanRepository.findByMemberEmail(email);
    }
}
