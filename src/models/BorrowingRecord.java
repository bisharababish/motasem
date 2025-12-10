package src.models;

import java.util.Date;

public class BorrowingRecord {
    // Record attributes
    private User user; // User who borrowed the book
    private Book book; // Book that was borrowed
    private Date borrowDate; // Timestamp when book was borrowed
    private BorrowingRecord next; // Pointer to next record in linked list

    // Constructor - creates a new borrowing record with current timestamp
    public BorrowingRecord(User user, Book book) {
        this.user = user;
        this.book = book;
        this.borrowDate = new Date(); // Capture current date and time
        this.next = null; // Initialize next as null (end of list)
    }

    // Getter for user
    public User getUser() {
        return user;
    }

    // Getter for book
    public Book getBook() {
        return book;
    }

    // Getter for borrow date
    public Date getBorrowDate() {
        return borrowDate;
    }

    // Getter for next record in linked list
    public BorrowingRecord getNext() {
        return next;
    }

    // Setter for next record (used to link records together)
    public void setNext(BorrowingRecord next) {
        this.next = next;
    }

    // Returns formatted string representation of the borrowing record
    @Override
    public String toString() {
        return String.format("%s borrowed '%s' on %s",
                user.getName(), book.getTitle(), borrowDate);
    }
}