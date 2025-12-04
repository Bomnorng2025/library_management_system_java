package co.istad.libraryManagementSystem;

import java.time.LocalDate;

public class BorrowingRecord {
    protected static int nextId = 1;

    private int id;
    private int memberId;
    private String bookTitle;
    private LocalDate borrowDate;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;
    private boolean isReturned;

    public BorrowingRecord(int memberId, String bookTitle, LocalDate expectedReturnDate) {
        this.id = nextId++;
        this.memberId = memberId;
        this.bookTitle = bookTitle;
        this.borrowDate = LocalDate.now();
        this.expectedReturnDate = expectedReturnDate;
        this.isReturned = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public int getMemberId() { return memberId; }
    public String getBookTitle() { return bookTitle; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public boolean isReturned() { return isReturned; }
    public void setReturned(boolean returned) { isReturned = returned; }
}