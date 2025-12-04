package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookDatabase {
    private List<Book> books;

    public BookDatabase() {
        books = new ArrayList<>();

        // Initialize with multiple copies
        Book b1 = new Book("Book title1", "Koko", "Comic", LocalDate.of(2016, 6, 12), 5);
        Book b2 = new Book("Book title2", "jame", "Fiction", LocalDate.of(2018, 1, 1), 3);
        Book b3 = new Book("Book title3", "John", "Science", LocalDate.of(2020, 10, 25), 10);
        Book b4 = new Book("Java Programming", "Bora", "Science", LocalDate.of(2022, 5, 15), 2);

        books.add(b1);
        books.add(b2);
        books.add(b3);
        books.add(b4);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }
}