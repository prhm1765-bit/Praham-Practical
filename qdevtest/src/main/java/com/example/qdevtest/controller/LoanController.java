package com.example.qdevtest.controller;

import com.example.qdevtest.model.Loan;
import com.example.qdevtest.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/issue")
    public Loan issue(@RequestParam Long bookId, @RequestParam Long memberId) {
        return loanService.issue(bookId, memberId);
    }

    @PostMapping("/return/{loanId}")
    public Loan returnBook(@PathVariable Long loanId) {
        return loanService.returnBook(loanId);
    }

    @GetMapping("/overdue")
    public List<Loan> overdue() {
        return loanService.getOverdue();
    }

    @GetMapping("/history/{memberId}")
    public List<Loan> history(@PathVariable Long memberId) {
        return loanService.getLoanHistory(memberId);
    }

    @GetMapping("/history/email")
    public List<Loan> historyByEmail(@RequestParam String email) {
        return loanService.getLoanHistoryByEmail(email);
    }
}
