package com.infobyte.library.service;

import com.infobyte.library.model.Book;
import com.infobyte.library.model.IssueRecord;
import com.infobyte.library.model.User;
import com.infobyte.library.repository.BookRepository;
import com.infobyte.library.repository.IssueRecordRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class IssueService {
    private final IssueRecordRepository issueRecordRepository;
    private final BookRepository bookRepository;

    public IssueService(IssueRecordRepository issueRecordRepository, BookRepository bookRepository) {
        this.issueRecordRepository = issueRecordRepository;
        this.bookRepository = bookRepository;
    }

    public void issueBook(User user, Book book) {
        if (book.getAvailableQuantity() > 0) {
            book.setAvailableQuantity(book.getAvailableQuantity() - 1);
            bookRepository.save(book);

            IssueRecord record = new IssueRecord();
            record.setUser(user);
            record.setBook(book);
            record.setIssueDate(LocalDate.now());
            record.setDueDate(LocalDate.now().plusDays(14)); // 14 days issue period
            record.setStatus("ISSUED");
            issueRecordRepository.save(record);
        } else {
            throw new RuntimeException("Book not available");
        }
    }

    public void returnBook(Long issueId) {
        IssueRecord record = issueRecordRepository.findById(issueId).orElseThrow();
        if ("ISSUED".equals(record.getStatus())) {
            record.setStatus("RETURNED");
            record.setReturnDate(LocalDate.now());
            
            // Calculate fine if overdue (₹5 per day)
            long daysOverdue = ChronoUnit.DAYS.between(record.getDueDate(), record.getReturnDate());
            if (daysOverdue > 0) {
                record.setFineAmount(daysOverdue * 5.0);
            }

            Book book = record.getBook();
            book.setAvailableQuantity(book.getAvailableQuantity() + 1);
            
            bookRepository.save(book);
            issueRecordRepository.save(record);
        }
    }

    public List<IssueRecord> getIssuesByUser(User user) {
        return issueRecordRepository.findByUser(user);
    }

    public List<IssueRecord> getAllIssues() {
        return issueRecordRepository.findAll();
    }
    
    public void markFineAsPaid(Long issueId) {
        IssueRecord record = issueRecordRepository.findById(issueId).orElseThrow();
        record.setFinePaid(true);
        issueRecordRepository.save(record);
    }
}
