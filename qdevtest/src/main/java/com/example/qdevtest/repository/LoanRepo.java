package com.example.qdevtest.repository;

import com.example.qdevtest.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface LoanRepo extends JpaRepository<Loan,Long> {

    @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.member.id = :memberId AND l.returnDate IS NULL")
    Loan findActiveLoan(Long bookId, Long memberId);

    @Query("SELECT l FROM Loan l WHERE l.dueDate < :today AND l.returnDate IS NULL")
    List<Loan> findOverdue(LocalDate today);

    List<Loan> findByMemberId(Long memberId);

    @Query("SELECT l.book.id AS bookId, COUNT(l.id) AS borrowCount FROM Loan l GROUP BY l.book.id ORDER BY borrowCount DESC")
    List<Object[]> getBorrowCounts();

    @Query("SELECT l FROM Loan l WHERE l.member.email = :email")
    List<Loan> findByMemberEmail(String email);

}
