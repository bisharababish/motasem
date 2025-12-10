import src.library.*;
import src.models.*;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static LibraryManagementSystem library = new LibraryManagementSystem();

    public static void main(String[] args) {
        initializeLibrary();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBookMenu();
                    break;
                case 2:
                    removeBookMenu();
                    break;
                case 3:
                    searchBookMenu();
                    break;
                case 4:
                    displayAllBooksMenu();
                    break;
                case 5:
                    addUserMenu();
                    break;
                case 6:
                    borrowBookMenu();
                    break;
                case 7:
                    returnBookMenu();
                    break;
                case 8:
                    displayBorrowedBooksMenu();
                    break;
                case 9:
                    displayAvailableBooksMenu();
                    break;
                case 10:
                    displayRequestQueueMenu();
                    break;
                case 11:
                    displayBorrowingRecordsMenu();
                    break;
                case 12:
                    displayRecentReturnsMenu();
                    break;
                case 13:
                    displayAllUsersMenu();
                    break;
                case 0:
                    System.out.println("\nThank you for using the Library Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void initializeLibrary() {
        System.out.println("=== Library Management System ===");
        System.out.println("Welcome to the Library Management System!\n");
    }

    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM - MENU");
        System.out.println("========================================");
        System.out.println("1.  Add Book");
        System.out.println("2.  Remove Book");
        System.out.println("3.  Search Books");
        System.out.println("4.  Display All Books");
        System.out.println("5.  Add User");
        System.out.println("6.  Borrow Book");
        System.out.println("7.  Return Book");
        System.out.println("8.  Display Borrowed Books");
        System.out.println("9.  Display Available Books");
        System.out.println("10. Display Request Queue");
        System.out.println("11. Display Borrowing Records");
        System.out.println("12. Display Recent Returns");
        System.out.println("13. Display All Users");
        System.out.println("0.  Exit");
        System.out.println("========================================");
    }

    private static void addBookMenu() {
        System.out.println("\n--- Add New Book ---");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        library.addBook(new Book(title, author, isbn));
    }

    private static void removeBookMenu() {
        System.out.println("\n--- Remove Book ---");
        System.out.print("Enter ISBN of book to remove: ");
        String isbn = scanner.nextLine();
        library.removeBook(isbn);
    }

    private static void searchBookMenu() {
        System.out.println("\n--- Search Books ---");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        int choice = getIntInput("Enter your choice: ");

        if (choice == 1) {
            System.out.print("Enter book title: ");
            String title = scanner.nextLine();
            Book book = library.searchByTitle(title);
            if (book != null) {
                System.out.println("\nBook found:");
                System.out.println(book);
            } else {
                System.out.println("\nBook not found!");
            }
        } else if (choice == 2) {
            System.out.print("Enter author name: ");
            String author = scanner.nextLine();
            ArrayList<Book> books = library.searchByAuthor(author);
            if (books.isEmpty()) {
                System.out.println("\nNo books found by this author!");
            } else {
                System.out.println("\nBooks found:");
                for (Book book : books) {
                    System.out.println(book);
                }
            }
        } else {
            System.out.println("\nInvalid choice!");
        }
    }

    private static void displayAllBooksMenu() {
        library.displayAllBooks();
    }

    private static void addUserMenu() {
        System.out.println("\n--- Add New User ---");
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();

        library.addUser(new User(name, userId));
    }

    private static void borrowBookMenu() {
        System.out.println("\n--- Borrow Book ---");
        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter book title: ");
        String bookTitle = scanner.nextLine();

        library.borrowBook(userId, bookTitle);
    }

    private static void returnBookMenu() {
        System.out.println("\n--- Return Book ---");
        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter book title: ");
        String bookTitle = scanner.nextLine();

        library.returnBook(userId, bookTitle);
    }

    private static void displayBorrowedBooksMenu() {
        library.displayBorrowedBooks();
    }

    private static void displayAvailableBooksMenu() {
        library.displayAvailableBooks();
    }

    private static void displayRequestQueueMenu() {
        System.out.println("\n--- Display Request Queue ---");
        System.out.print("Enter book title: ");
        String bookTitle = scanner.nextLine();
        library.displayRequestQueue(bookTitle);
    }

    private static void displayBorrowingRecordsMenu() {
        library.displayBorrowingRecords();
    }

    private static void displayRecentReturnsMenu() {
        library.displayRecentReturns();
    }

    private static void displayAllUsersMenu() {
        library.displayAllUsers();
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input! " + prompt);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return input;
    }
}