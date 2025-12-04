package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.List;

public interface TransactionService {
    // UPDATED: Added expectedReturnDate
    boolean borrowBook(int memberId, String bookTitle, LocalDate expectedReturnDate);
    boolean returnBook(int memberId, String bookTitle);

    List<BorrowingRecord> getAllBorrowedBooks();
    List<BorrowingRecord> getAllRecords();

    int getBorrowedCount(String bookTitle);
}