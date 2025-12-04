package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookServiceImpl implements BookService {

    private final BookDatabase bookDatabase;

    public BookServiceImpl() {
        this.bookDatabase = new BookDatabase();
    }

    @Override
    public void addBook(String title, String author, String genre, LocalDate publishDate, int totalCopies) {
        Book newBook = new Book(title, author, genre, publishDate, totalCopies);
        bookDatabase.addBook(newBook);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookDatabase.getBooks();
    }

    @Override
    public Book findBookByTitle(String title) {
        return bookDatabase.getBooks().stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Book> findBookByAuthor(String author) {
        return bookDatabase.getBooks().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .toList();
    }

    @Override
    public List<Book> findBookByGenre(String genre) {
        return bookDatabase.getBooks().stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    @Override
    public boolean updateBook(String oldTitle, Book newData) {
        Optional<Book> bookOpt = bookDatabase.getBooks().stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(oldTitle))
                .findFirst();

        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();

            // update if the new value is not null/default
            if (newData.getTitle() != null) book.setTitle(newData.getTitle());
            if (newData.getAuthor() != null) book.setAuthor(newData.getAuthor());
            if (newData.getGenre() != null) book.setGenre(newData.getGenre());
            if (newData.getPublishDate() != null) book.setPublishDate(newData.getPublishDate());

            // Total
            if (newData.getTotalCopies() != book.getTotalCopies()) {
                book.setTotalCopies(newData.getTotalCopies());
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteBook(String title) {
        return bookDatabase.getBooks()
                .removeIf(book -> book.getTitle().equalsIgnoreCase(title));
    }
}