package src.library;

import src.models.*;
import src.datastructures.*;
import java.util.*;

public class LibraryManagementSystem {
    // Library data structures
    private ArrayList<Book> inventory; // All books in the library
    private ArrayList<User> users; // All registered users
    private BorrowingRecordList borrowingRecords; // Linked list of borrowing transactions
    private HashMap<String, RequestQueue> requestQueues; // Queue for each book's requests
    private ReturnStack returnStack; // Stack of recently returned books

    // Constructor - initializes all data structures
    public LibraryManagementSystem() {
        inventory = new ArrayList<>();
        users = new ArrayList<>();
        borrowingRecords = new BorrowingRecordList();
        requestQueues = new HashMap<>();
        returnStack = new ReturnStack();
    }

    // Adds a new book to the library inventory
    public void addBook(Book book) {
        inventory.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Removes a book from inventory by ISBN
    public void removeBook(String isbn) {
        boolean removed = inventory.removeIf(book -> book.getIsbn().equals(isbn));
        if (removed) {
            System.out.println("Book with ISBN " + isbn + " removed.");
        } else {
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    // Searches for a book by title (case-insensitive, exact match)
    public Book searchByTitle(String title) {
        for (Book book : inventory) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null; // Book not found
    }

    // Searches for all books by author (case-insensitive, partial match)
    public ArrayList<Book> searchByAuthor(String author) {
        ArrayList<Book> results = new ArrayList<>();
        for (Book book : inventory) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    // Adds a new user to the library system
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    // Helper method - finds a user by their ID
    private User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null; // User not found
    }

    // Allows a user to borrow a book
    public void borrowBook(String userId, String bookTitle) {
        // Find the user
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        // Find the book
        Book book = searchByTitle(bookTitle);
        if (book == null) {
            System.out.println("Book not found in inventory.");
            return;
        }

        // Check if book is available
        if (book.isAvailable()) {
            // Book is available - complete the borrowing
            book.setAvailable(false);
            user.borrowBook(book);
            borrowingRecords.addRecord(user, book);
            System.out.println(user.getName() + " borrowed '" + book.getTitle() + "'");
        } else {
            // Book is unavailable - add user to request queue
            System.out.println("Book is currently unavailable.");
            requestQueues.putIfAbsent(book.getIsbn(), new RequestQueue());
            requestQueues.get(book.getIsbn()).addRequest(user);
        }
    }

    // Allows a user to return a book
    public void returnBook(String userId, String bookTitle) {
        // Find the user
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        // Find the book
        Book book = searchByTitle(bookTitle);
        if (book == null) {
            System.out.println("Book not found in inventory.");
            return;
        }

        // Verify user actually borrowed this book
        if (!user.getBorrowedBooks().contains(book)) {
            System.out.println(user.getName() + " has not borrowed this book.");
            return;
        }

        // Process the return
        user.returnBook(book);
        borrowingRecords.removeRecord(user, book);
        returnStack.pushBook(book);

        // Check if anyone is waiting for this book
        RequestQueue queue = requestQueues.get(book.getIsbn());
        if (queue != null && !queue.isEmpty()) {
            // Give book to next user in queue
            User nextUser = queue.getNextUser();
            System.out.println("Notifying " + nextUser.getName() + " that '" +
                    book.getTitle() + "' is now available.");
            book.setAvailable(false);
            nextUser.borrowBook(book);
            borrowingRecords.addRecord(nextUser, book);
        } else {
            // No one waiting - mark book as available
            book.setAvailable(true);
        }

        System.out.println(user.getName() + " returned '" + book.getTitle() + "'");
    }

    // Displays all books in the library
    public void displayAllBooks() {
        System.out.println("\n=== Library Inventory ===");
        if (inventory.isEmpty()) {
            System.out.println("No books in inventory.");
            return;
        }
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i));
        }
    }

    // Displays only books that are currently borrowed
    public void displayBorrowedBooks() {
        System.out.println("\n=== Books Currently on Loan ===");
        boolean found = false;
        for (Book book : inventory) {
            if (!book.isAvailable()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books currently on loan.");
        }
    }

    // Displays only books that are available to borrow
    public void displayAvailableBooks() {
        System.out.println("\n=== Available Books ===");
        boolean found = false;
        for (Book book : inventory) {
            if (book.isAvailable()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available.");
        }
    }

    // Displays the request queue for a specific book
    public void displayRequestQueue(String bookTitle) {
        Book book = searchByTitle(bookTitle);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("\n=== Request Queue for '" + book.getTitle() + "' ===");
        RequestQueue queue = requestQueues.get(book.getIsbn());
        if (queue == null || queue.isEmpty()) {
            System.out.println("No requests for this book.");
        } else {
            queue.displayQueue();
        }
    }

    // Displays all borrowing records (history)
    public void displayBorrowingRecords() {
        System.out.println("\n=== Borrowing Records ===");
        borrowingRecords.displayRecords();
    }

    // Displays recently returned books
    public void displayRecentReturns() {
        System.out.println("\n=== Recently Returned Books ===");
        returnStack.displayRecentReturns();
    }

    // Displays all users and their borrowed books
    public void displayAllUsers() {
        System.out.println("\n=== All Users ===");
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            System.out.println((i + 1) + ". " + user);
            // Show borrowed books if any
            if (!user.getBorrowedBooks().isEmpty()) {
                System.out.println("   Borrowed books:");
                for (Book book : user.getBorrowedBooks()) {
                    System.out.println("   - " + book.getTitle());
                }
            }
        }
    }
}