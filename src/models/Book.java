package src.models;

public class Book {
    // Book attributes
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable; // Tracks if book is available or checked out

    // Constructor - creates a new book (available by default)
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true; // New books are available
    }

    // Getter for book title
    public String getTitle() {
        return title;
    }

    // Getter for book author
    public String getAuthor() {
        return author;
    }

    // Getter for book ISBN
    public String getIsbn() {
        return isbn;
    }

    // Checks if book is available for borrowing
    public boolean isAvailable() {
        return isAvailable;
    }

    // Sets book availability status (true = available, false = checked out)
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Returns formatted string representation of the book
    @Override
    public String toString() {
        return String.format("'%s' by %s [ISBN: %s] - %s",
                title, author, isbn, isAvailable ? "Available" : "Checked Out");
    }
}