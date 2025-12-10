package src.datastructures;

import src.models.BorrowingRecord;
import src.models.User;
import src.models.Book;

public class BorrowingRecordList {
    private BorrowingRecord head; // First node in the linked list
    
    // Adds a new borrowing record to the end of the list
    public void addRecord(User user, Book book) {
        // Create a new record node
        BorrowingRecord newRecord = new BorrowingRecord(user, book);
        
        // If list is empty, make this the first node
        if (head == null) {
            head = newRecord;
        } else {
            // Traverse to the last node
            BorrowingRecord current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            // Attach new record at the end
            current.setNext(newRecord);
        }
    }
    
    // Removes a specific borrowing record from the list
    public void removeRecord(User user, Book book) {
        // Return if list is empty
        if (head == null) return;
        
        // Check if the head node is the one to remove
        if (head.getUser().equals(user) && head.getBook().equals(book)) {
            head = head.getNext(); // Remove head
            return;
        }
        
        // Search through the rest of the list
        BorrowingRecord current = head;
        while (current.getNext() != null) {
            // Check if the next node matches
            if (current.getNext().getUser().equals(user) && 
                current.getNext().getBook().equals(book)) {
                // Remove by skipping over the node
                current.setNext(current.getNext().getNext());
                return;
            }
            current = current.getNext();
        }
    }
    
    // Displays all borrowing records
    public void displayRecords() {
        // Check if list is empty
        if (head == null) {
            System.out.println("No borrowing records.");
            return;
        }
        
        // Traverse and print each record
        BorrowingRecord current = head;
        while (current != null) {
            System.out.println(current);
            current = current.getNext();
        }
    }
}