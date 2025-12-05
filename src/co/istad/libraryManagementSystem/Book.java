package co.istad.libraryManagementSystem;

import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String genre;
    private LocalDate publishDate;
    private int totalBooks;

    public Book() {}

    public Book(String title, String author, String genre, LocalDate publishDate, int totalBooks) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishDate = publishDate;
        this.totalBooks = totalBooks;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public LocalDate getPublishDate() { return publishDate; }
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
    public int getTotalBooks() { return totalBooks; }
    public void setTotalBooks(int totalBooks) { this.totalBooks = totalBooks; }
}