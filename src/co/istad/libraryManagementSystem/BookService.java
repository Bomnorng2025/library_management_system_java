package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.List;

public interface BookService {
    void addBook(String title, String author, String genre, LocalDate publishDate, int totalCopies);
    List<Book> getAllBooks();
    Book findBookByTitle(String title);

    // Search methods
    List<Book> findBookByAuthor(String author);
    List<Book> findBookByGenre(String genre);

    boolean updateBook(String oldTitle, Book newData);
    boolean deleteBook(String title);
}