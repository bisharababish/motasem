package src.models;

import java.util.ArrayList;

public class User {
    // User attributes
    private String name;
    private String userId;
    private ArrayList<Book> borrowedBooks; // List of books currently borrowed by this user

    // Constructor - creates a new user with empty borrowed books list
    public User(String name, String userId) {
        this.name = name;
        this.userId = userId;
        this.borrowedBooks = new ArrayList<>(); // Initialize empty list
    }

    // Getter for user name
    public String getName() {
        return name;
    }

    // Getter for user ID
    public String getUserId() {
        return userId;
    }

    // Getter for list of borrowed books
    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Adds a book to the user's borrowed books list
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    // Removes a book from the user's borrowed books list
    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    // Returns formatted string representation of the user
    @Override
    public String toString() {
        return String.format("%s (ID: %s) - %d books borrowed",
                name, userId, borrowedBooks.size());
    }
}