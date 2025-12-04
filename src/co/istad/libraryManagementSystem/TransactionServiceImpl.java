package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class TransactionServiceImpl implements TransactionService {

    private final TransactionDatabase transactionDatabase;
    private final BookService bookService;
    private final MemberService memberService;

    public TransactionServiceImpl(BookService bookService, MemberService memberService) {
        this.transactionDatabase = new TransactionDatabase();
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @Override
    public int getBorrowedCount(String bookTitle) {
        return (int) transactionDatabase.getRecords().stream()
                .filter(record -> record.getBookTitle().equalsIgnoreCase(bookTitle) && !record.isReturned())
                .count();
    }

    @Override
    public boolean borrowBook(int memberId, String bookTitle, LocalDate expectedReturnDate) {
        // 1. Check if member exists
        if (memberService.findMemberById(memberId) == null) {
            DisplayUtil.showFailureMsg("Member ID not found.");
            return false;
        }

        // 2. Get Book details
        Book book = bookService.findBookByTitle(bookTitle);
        if (book == null) {
            DisplayUtil.showFailureMsg(String.format("Book '%s' not found.", bookTitle));
            return false;
        }

        // 3. Calculate Availability
        int totalCopies = book.getTotalCopies();
        int borrowedCount = getBorrowedCount(bookTitle);
        int availableCopies = totalCopies - borrowedCount;

        if (availableCopies > 0) {
            // 4. Create a new record
            BorrowingRecord record = new BorrowingRecord(memberId, bookTitle, expectedReturnDate);
            transactionDatabase.addRecord(record);
            DisplayUtil.showSuccessMsg(String.format("Book '%s' borrowed successfully | Expected Return: %s | Book remaining: %d",
                    bookTitle, expectedReturnDate.toString(), availableCopies - 1));
            return true;
        } else {
            DisplayUtil.showFailureMsg(String.format("All %d books of '%s' are currently borrowed.", totalCopies, bookTitle));
            return false;
        }
    }

    @Override
    public boolean returnBook(int memberId, String bookTitle) {
        // 1. Find the active borrowing record for the member and book
        Optional<BorrowingRecord> recordOpt = transactionDatabase.getRecords().stream()
                .filter(record -> record.getMemberId() == memberId &&
                        record.getBookTitle().equalsIgnoreCase(bookTitle) &&
                        !record.isReturned())
                .findFirst();

        if (recordOpt.isEmpty()) {
            DisplayUtil.showFailureMsg("No active borrowing record found for this member and book.");
            return false;
        }

        // 2. Update the record
        BorrowingRecord record = recordOpt.get();
        record.setActualReturnDate(LocalDate.now());
        record.setReturned(true);

        // 3. Get Book details to calculate remaining books
        Book book = bookService.findBookByTitle(bookTitle);

        int borrowedAfterReturn = getBorrowedCount(bookTitle);
        int availableCopies = (book != null)
                ? book.getTotalCopies() - borrowedAfterReturn
                : -1;

        DisplayUtil.showSuccessMsg(String.format("Book '%s' returned successfully by Member ID %d | Book available: %d",
                bookTitle, memberId, availableCopies));
        return true;
    }

    @Override
    public List<BorrowingRecord> getAllBorrowedBooks() {
        return transactionDatabase.getRecords().stream()
                .filter(record -> !record.isReturned())
                .toList();
    }

    @Override
    public List<BorrowingRecord> getAllRecords() {
        return transactionDatabase.getRecords();
    }
}