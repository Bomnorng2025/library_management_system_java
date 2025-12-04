package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.List;

public class LibraryApp {
    public static void main(String[] args) {

        BookService bookService = new BookServiceImpl();
        MemberService memberService = new MemberServiceImpl();
        TransactionService transactionService = new TransactionServiceImpl(bookService, memberService);

        do {
            System.out.print(DisplayUtil.MENU);

            Integer menuOpt = InputUtil.getInteger(" >> Enter option : ");
            System.out.println();

            switch (menuOpt) {
                case 1 -> { // Book Management
                    int bookOpt;
                    do {
                        System.out.print(DisplayUtil.BOOK_MENU);
                        bookOpt = InputUtil.getInteger(" >> Enter option : ");
                        System.out.println();

                        switch (bookOpt) {
                            case 1 -> {
                                System.out.println("[+] Books list");
                                DisplayUtil.table(bookService.getAllBooks(), transactionService);
                            }
                            case 2 -> { // Search book
                                int searchOpt;
                                do {
                                    System.out.print(DisplayUtil.BOOK_SEARCH_MENU);
                                    searchOpt = InputUtil.getInteger(" >> Enter search option : ");
                                    System.out.println();
                                    List<Book> searchResults = List.of();

                                    switch (searchOpt) {
                                        case 1 -> {
                                            String title = InputUtil.getText("Enter Title to search: ");
                                            Book foundBook = bookService.findBookByTitle(title);
                                            searchResults = foundBook != null ? List.of(foundBook) : List.of();
                                        }
                                        case 2 -> {
                                            String author = InputUtil.getText("Enter Author to search: ");
                                            searchResults = bookService.findBookByAuthor(author);
                                        }
                                        case 3 -> {
                                            String genre = InputUtil.getText("Enter Genre to search: ");
                                            searchResults = bookService.findBookByGenre(genre);
                                        }
                                        case 0 -> { break; }
                                        default -> DisplayUtil.showFailureMsg("Invalid search option.");
                                    }
                                    if (searchOpt != 0) {
                                        if (searchResults.isEmpty()) {
                                            DisplayUtil.printf("No books found matching criteria.");
                                        } else {
                                            DisplayUtil.table(searchResults, transactionService);
                                        }
                                    }
                                } while(searchOpt != 0);
                            }
                            case 3 -> { // Add new book
                                String title = InputUtil.getText("Enter Title: ");
                                String author = InputUtil.getText("Enter Author: ");
                                String genre = InputUtil.getText("Enter Genre: ");
                                int year = InputUtil.getInteger("Enter Publish Year (YYYY): ");
                                int month = InputUtil.getInteger("Enter Publish Month (MM): ");
                                int day = InputUtil.getInteger("Enter Publish Day (DD): ");
                                int totalCopies = InputUtil.getInteger("Enter Total Number of book: ");

                                LocalDate publishDate = LocalDate.of(year, month, day);
                                bookService.addBook(title, author, genre, publishDate, totalCopies);
                                DisplayUtil.showSuccessMsg("Book added");
                            }
                            case 4 -> { // Update book by Title (Optional Input)
                                String oldTitle = InputUtil.getText("Enter Title of book to UPDATE: ");
                                Book existingBook = bookService.findBookByTitle(oldTitle);

                                if (existingBook != null) {
                                    DisplayUtil.printf("Updating Book: %s", existingBook.getTitle());

                                    // Get optional updates, keeping original if skipped
                                    String newTitle = InputUtil.getOptionalText("Enter new Title", existingBook.getTitle());
                                    String newAuthor = InputUtil.getOptionalText("Enter new Author", existingBook.getAuthor());
                                    String newGenre = InputUtil.getOptionalText("Enter new Genre", existingBook.getGenre());
                                    Integer newTotalCopies = InputUtil.getOptionalInteger("Enter new Total Number of book", existingBook.getTotalCopies());

                                    LocalDate newPublishDate = existingBook.getPublishDate();

                                    // Optional Date Update Logic (Simplified)
                                    Integer newYear = InputUtil.getOptionalInteger("Enter new Publish Year (YYYY)", newPublishDate.getYear());
                                    if (newYear != null) {
                                        int month = InputUtil.getInteger("Enter new Publish Month (MM): ");
                                        int day = InputUtil.getInteger("Enter new Publish Day (DD): ");
                                        newPublishDate = LocalDate.of(newYear, month, day);
                                    }

                                    Book newBookData = new Book(
                                            newTitle != null ? newTitle : existingBook.getTitle(),
                                            newAuthor != null ? newAuthor : existingBook.getAuthor(),
                                            newGenre != null ? newGenre : existingBook.getGenre(),
                                            newPublishDate,
                                            newTotalCopies != null ? newTotalCopies : existingBook.getTotalCopies()
                                    );

                                    if (bookService.updateBook(oldTitle, newBookData)) {
                                        DisplayUtil.showSuccessMsg("Book updated successfully.");
                                    }
                                } else {
                                    DisplayUtil.showFailureMsg("Book not found for update.");
                                }
                            }
                            case 5 -> { // Delete book by Title
                                String title = InputUtil.getText("Enter Title of book to DELETE: ");
                                if (transactionService.getBorrowedCount(title) > 0) {
                                    DisplayUtil.showFailureMsg("Cannot delete book. There are outstanding borrowed.");
                                } else if (bookService.deleteBook(title)) {
                                    DisplayUtil.showSuccessMsg("Book deleted");
                                } else {
                                    DisplayUtil.showFailureMsg("Book not found for deletion.");
                                }
                            }
                            case 0 -> { break; }
                            default -> DisplayUtil.showFailureMsg("Invalid option.");
                        }
                    } while (bookOpt != 0);
                }

                case 2 -> { // Member Management
                    int memberOpt;
                    do {
                        System.out.print(DisplayUtil.MEMBER_MENU);
                        memberOpt = InputUtil.getInteger(" >> Enter option : ");
                        System.out.println();

                        switch (memberOpt) {
                            case 1 -> {
                                System.out.println("[+] Members list");
                                DisplayUtil.table(memberService.getAllMembers());
                            }
                            case 2 -> { // Search member
                                int searchOpt;
                                do {
                                    System.out.print(DisplayUtil.MEMBER_SEARCH_MENU);
                                    searchOpt = InputUtil.getInteger(" >> Enter search option : ");
                                    System.out.println();

                                    List<Member> searchResults = List.of();

                                    switch (searchOpt) {
                                        case 1 -> {
                                            int id = InputUtil.getInteger("Enter Member ID to search: ");
                                            Member found = memberService.findMemberById(id);
                                            searchResults = found != null ? List.of(found) : List.of();
                                        }
                                        case 2 -> {
                                            String name = InputUtil.getText("Enter Member Name to search: ");
                                            searchResults = memberService.findMemberByName(name);
                                        }
                                        case 3 -> {
                                            String gender = InputUtil.getText("Enter Member Gender to search: ");
                                            searchResults = memberService.findMemberByGender(gender);
                                        }
                                        case 4 -> {
                                            String phone = InputUtil.getText("Enter Member Phone Number to search: ");
                                            searchResults = memberService.findMemberByPhone(phone);
                                        }
                                        case 0 -> { break; }
                                        default -> DisplayUtil.showFailureMsg("Invalid search option.");
                                    }
                                    if (searchOpt != 0) {
                                        if (searchResults.isEmpty()) {
                                            DisplayUtil.printf("No members found matching criteria.");
                                        } else {
                                            DisplayUtil.table(searchResults);
                                        }
                                    }
                                } while(searchOpt != 0);
                            }
                            case 3 -> { // Add new member
                                String name = InputUtil.getText("Enter Name: ");
                                String gender = InputUtil.getText("Enter Gender: ");
                                String phone = InputUtil.getValidatedPhone("Enter Phone Number (9-10 digits): ");
                                memberService.addMember(name, gender, phone);
                                DisplayUtil.showSuccessMsg("Member added");
                            }
                            case 4 -> { // Update member by ID
                                int id = InputUtil.getInteger("Enter Member ID to UPDATE: ");
                                Member existingMember = memberService.findMemberById(id);

                                if (existingMember != null) {
                                    DisplayUtil.printf("Updating Member ID: %d", id);

                                    String newName = InputUtil.getOptionalText("Enter new Name", existingMember.getName());
                                    String newGender = InputUtil.getOptionalText("Enter new Gender", existingMember.getGender());
                                    String newPhone = InputUtil.getOptionalValidatedPhone("Enter new Phone Number (9-10 digits)", existingMember.getPhoneNumber());

                                    memberService.updateMember(id, newName, newGender, newPhone);
                                    DisplayUtil.showSuccessMsg("Member updated");
                                } else {
                                    DisplayUtil.showFailureMsg("Member not found for update.");
                                }
                            }
                            case 5 -> { // Delete member by ID
                                int id = InputUtil.getInteger("Enter Member ID to DELETE: ");
                                if (memberService.deleteMember(id)) {
                                    DisplayUtil.showSuccessMsg("Member deleted");
                                } else {
                                    DisplayUtil.showFailureMsg("Member not found for deletion.");
                                }
                            }
                            case 0 -> { break; }
                            default -> DisplayUtil.showFailureMsg("Invalid option.");
                        }
                    } while (memberOpt != 0);
                }
                case 3 -> { // Borrowing and Returning (with Return Date)
                    int transOpt;
                    do {
                        System.out.print(DisplayUtil.TRANSACTION_MENU);
                        transOpt = InputUtil.getInteger(" >> Enter option : ");
                        System.out.println();

                        switch (transOpt) {
                            case 1 -> { // Borrow Book
                                int memberId = InputUtil.getInteger("Enter Member ID: ");
                                String bookTitle = InputUtil.getText("Enter Book Title to borrow: ");

                                // Input Expected Return Date
                                DisplayUtil.printf("--- Enter Expected Return Date ---");
                                int year = InputUtil.getInteger("Enter Expected Return Year (YYYY): ");
                                int month = InputUtil.getInteger("Enter Expected Return Month (MM): ");
                                int day = InputUtil.getInteger("Enter Expected Return Day (DD): ");
                                LocalDate expectedReturnDate = LocalDate.of(year, month, day);

                                transactionService.borrowBook(memberId, bookTitle, expectedReturnDate);
                            }
                            case 2 -> { // Return Book
                                int memberId = InputUtil.getInteger("Enter Member ID: ");
                                String bookTitle = InputUtil.getText("Enter Book Title to return: ");
                                transactionService.returnBook(memberId, bookTitle);
                            }
                            case 0 -> { break; }
                            default -> DisplayUtil.showFailureMsg("Invalid option.");
                        }
                    } while (transOpt != 0);
                }

                case 4 -> { // Show Data Menu
                    int showOpt;
                    do {
                        System.out.print(DisplayUtil.SHOW_MENU);
                        showOpt = InputUtil.getInteger(" >> Enter option : ");
                        System.out.println();

                        switch (showOpt) {
                            case 1 -> {
                                DisplayUtil.printf("[+] ALL BOOKS [+]");
                                DisplayUtil.table(bookService.getAllBooks(), transactionService);
                            }
                            case 2 -> {
                                DisplayUtil.printf("[+] ALL MEMBERS [+]");
                                DisplayUtil.table(memberService.getAllMembers());
                            }
                            case 3 -> {
                                DisplayUtil.printf("[+] ALL TRANSACTION RECORDS [+]");
                                List<BorrowingRecord> records = transactionService.getAllRecords();
                                if (records.isEmpty()) {
                                    DisplayUtil.printf("No transaction records found.");
                                } else {
                                    DisplayUtil.tableTransaction(records);
                                }
                            }
                            case 0 -> { break; }
                            default -> DisplayUtil.showFailureMsg("Invalid option.");
                        }
                    } while (showOpt != 0);
                }

                case 0 -> {
                    System.out.println("-> Exit from program..!");
                    System.exit(0);
                }
                default -> DisplayUtil.showFailureMsg("Invalid option.");
            }
        } while (true);
    }
}