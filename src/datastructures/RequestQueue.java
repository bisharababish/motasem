package src.datastructures;

import src.models.User;
import java.util.Queue;
import java.util.LinkedList;

public class RequestQueue {
    private Queue<User> queue; // Queue to store users waiting for a book
    
    // Constructor - initializes an empty queue
    public RequestQueue() {
        queue = new LinkedList<>();
    }
    
    // Adds a user to the end of the queue (FIFO - First In First Out)
    public void addRequest(User user) {
        queue.offer(user); // Add user to the back of the queue
        System.out.println(user.getName() + " added to request queue.");
    }
    
    // Removes and returns the user at the front of the queue
    public User getNextUser() {
        return queue.poll(); // Remove and return the first user in line
    }
    
    // Checks if the queue is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    // Displays all users currently in the queue
    public void displayQueue() {
        // Check if queue is empty
        if (queue.isEmpty()) {
            System.out.println("No users in queue.");
            return;
        }
        
        // Display all users with their position in line
        System.out.println("Users in queue:");
        int position = 1;
        for (User user : queue) {
            System.out.println(position++ + ". " + user.getName());
        }
    }
}