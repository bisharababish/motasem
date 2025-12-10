package src.datastructures;

import src.models.Book;
import java.util.Stack;

public class ReturnStack {
    private Stack<Book> stack; // Stack to store recently returned books (LIFO - Last In First Out)

    // Constructor - initializes an empty stack
    public ReturnStack() {
        stack = new Stack<>();
    }

    // Adds a book to the top of the stack when it's returned
    public void pushBook(Book book) {
        stack.push(book); // Push book onto the top of the stack
        System.out.println("'" + book.getTitle() + "' added to recent returns.");
    }

    // Removes and returns the most recently returned book from the top of the stack
    public Book popBook() {
        // Check if stack is empty
        if (stack.isEmpty()) {
            return null;
        }
        return stack.pop(); // Remove and return the top book
    }

    // Displays all recently returned books from most recent to oldest
    public void displayRecentReturns() {
        // Check if stack is empty
        if (stack.isEmpty()) {
            System.out.println("No recent returns.");
            return;
        }
        
        // Display books from top to bottom (most recent first)
        System.out.println("Recently returned books:");
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println((stack.size() - i) + ". " + stack.get(i).getTitle());
        }
    }
}