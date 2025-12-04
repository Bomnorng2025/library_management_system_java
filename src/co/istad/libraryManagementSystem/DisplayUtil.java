package co.istad.libraryManagementSystem;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class DisplayUtil {
    public static String MENU = """
            +===================================+
            |===[ Library Management System ]===|
            +-----------------------------------+
            | 1. Book Management                |
            | 2. Member Management              |
            | 3. Borrowing and Returning Book   |
            | 4. Show Data                      |
            | 0. Exit                           |
            +===================================+
            """;

    public static String BOOK_MENU = """
            +===================================+
            |          Book Management          |
            +-----------------------------------+
            | 1. Show all books                 |
            | 2. Search book                    |
            | 3. Add new book                   |
            | 4. Update book by Title           |
            | 5. Delete book by Title           |
            | 0. Back                           |
            +===================================+
            """;

    public static String BOOK_SEARCH_MENU = """
            +===================================+
            |        Book Search Options        |
            +-----------------------------------+
            | 1. Search by Title                |
            | 2. Search by Author               |
            | 3. Search by Genre                |
            | 0. Back                           |
            +===================================+
            """;

    public static String MEMBER_MENU = """
            +===================================+
            |         Member Management         |
            +-----------------------------------+
            | 1. Show all members               |
            | 2. Search member                  |
            | 3. Add new member                 |
            | 4. Update member by ID            |
            | 5. Delete member by ID            |
            | 0. Back                           |
            +===================================+
            """;

    public static String MEMBER_SEARCH_MENU = """
            +===================================+
            |       Member Search Options       |
            +-----------------------------------+
            | 1. Search by ID                   |
            | 2. Search by Name                 |
            | 3. Search by Gender               |
            | 4. Search by Phone Number         |
            | 0. Back                           |
            +===================================+
            """;

    public static String TRANSACTION_MENU = """
            +===================================+
            |       Borrowing & Returning       |
            +-----------------------------------+
            | 1. Borrow Book                    |
            | 2. Return Book                    |
            | 0. Back                           |
            +===================================+
            """;

    public static String SHOW_MENU = """
            +===================================+
            |          Show Data Menu           |
            +-----------------------------------+
            | 1. List All Books                 |
            | 2. List All Members               |
            | 3. List All Borrow/Return Records |
            | 0. Back                           |
            +===================================+
            """;

    public static void printf(String format, Object... args) {
        System.out.printf(format + "\n", args);
    }

    public static void showSuccessMsg(String message) {
        System.out.println("-> " + message);
    }

    public static void showFailureMsg(String message) {
        System.out.println("-> " + message);
    }

    // Table for Books
    public static void table(List<Book> books, TransactionService transactionService) {
        Table t = new Table(7, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        t.addCell("TITLE");
        t.addCell("AUTHOR");
        t.addCell("GENRE");
        t.addCell("PUBLISH DATE");
        t.addCell("TOTAL");
        t.addCell("BORROWED");
        t.addCell("AVAILABLE");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (Book book : books) {
            int borrowedCopies = transactionService.getBorrowedCount(book.getTitle());
            int availableCopies = book.getTotalCopies() - borrowedCopies;

            t.addCell(book.getTitle());
            t.addCell(book.getAuthor());
            t.addCell(book.getGenre());
            t.addCell(book.getPublishDate().format(formatter));
            t.addCell(String.valueOf(book.getTotalCopies()));
            t.addCell(String.valueOf(borrowedCopies));
            t.addCell(String.valueOf(availableCopies));
        }
        System.out.println(t.render());
    }

    public static void table(Book book, TransactionService transactionService) {
        if (book == null) {
            System.out.println("-> Book not found.");
            return;
        }
        table(List.of(book), transactionService);
    }

    // Table for Members
    public static void table(List<Member> members) {
        Table t = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        t.addCell("ID");
        t.addCell("NAME");
        t.addCell("GENDER");
        t.addCell("PHONE");

        for (Member member : members) {
            t.addCell(String.valueOf(member.getId()));
            t.addCell(member.getName());
            t.addCell(member.getGender());
            t.addCell(member.getPhoneNumber());
        }
        System.out.println(t.render());
    }

    public static void table(Member member) {
        if (member == null) {
            System.out.println("-> Member not found.");
            return;
        }
        table(List.of(member));
    }

    // Table for Borrowing Records
    public static void tableTransaction(List<BorrowingRecord> records) {
        Table t = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        t.addCell("RECORD ID");
        t.addCell("MEMBER ID");
        t.addCell("BOOK TITLE");
        t.addCell("BORROW DATE");
        t.addCell("EXPECTED RETURN");
        t.addCell("RETURN STATUS");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (BorrowingRecord record : records) {
            t.addCell(String.valueOf(record.getId()));
            t.addCell(String.valueOf(record.getMemberId()));
            t.addCell(record.getBookTitle());
            t.addCell(record.getBorrowDate().format(formatter));
            t.addCell(record.getExpectedReturnDate().format(formatter));

            String status = record.isReturned()
                    ? "Returned on " + record.getActualReturnDate().format(formatter)
                    : "--- BORROWED ---";
            t.addCell(status);
        }
        System.out.println(t.render());
    }
}