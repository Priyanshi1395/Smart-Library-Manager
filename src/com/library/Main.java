
package com.library;

import java.util.Scanner;
import java.util.InputMismatchException; 

public class Main {
    
    private static final int ADD_BOOK = 1;
    private static final int ISSUE_BOOK = 2;
    private static final int RETURN_BOOK = 3;
    private static final int SHOW_BOOKS = 4;
    private static final int EXIT_APP = 5;

    public static void main(String[] args) {
        // Initialize the core library logic and the standard input reader
        Library libraryManager = new Library(); 
        Scanner userInputScanner = new Scanner(System.in); 

        System.out.println("Welcome to the Command Line Library Manager!");

        // The main application loop
        while (true) {
            displayMenu();

            // Handle potential non-integer input 
            int userChoice;
            try {
                System.out.print("Please enter your choice (1-5): ");
                userChoice = userInputScanner.nextInt();
                userInputScanner.nextLine(); // Consume the newline left over
            } catch (InputMismatchException e) {
                System.out.println("\n Invalid input. Please enter a number for your choice.");
                userInputScanner.nextLine(); // Clear the bad input from the scanner
                continue; // Restart the loop
            }

            // A typical, slightly complex switch statement
            switch (userChoice) {
                case ADD_BOOK:
                    handleBookAddition(libraryManager, userInputScanner);
                    break;

                case ISSUE_BOOK:
                    handleBookIssuing(libraryManager, userInputScanner);
                    break;

                case RETURN_BOOK:
                    handleBookReturn(libraryManager, userInputScanner);
                    break;

                case SHOW_BOOKS:
                    libraryManager.showBooks();
                    break;

                case EXIT_APP:
                    System.out.println("\n Thank you for using the Library Manager. Goodbye!");
                    userInputScanner.close(); // Remember to close the resource
                    return; // Exit the main method

                default:
                    System.out.println("\n Unknown command. Please select a number from " + ADD_BOOK + " to " + EXIT_APP + ".");
            }
        }
    }

    
    private static void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println(ADD_BOOK + ". Add a New Book to Inventory");
        System.out.println(ISSUE_BOOK + ". Issue/Checkout a Book");
        System.out.println(RETURN_BOOK + ". Return a Book");
        System.out.println(SHOW_BOOKS + ". View All Books");
        System.out.println(EXIT_APP + ". Exit Application");
    }

    
    private static void handleBookAddition(Library lib, Scanner scanner) {
        
        try {
            System.out.println("\n--- Add Book Details ---");
            System.out.print("Enter unique Book ID (must be a number): ");
            int bookId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Title (e.g., The Great Gatsby): ");
            String bookTitle = scanner.nextLine();

            System.out.print("Enter Author Name: ");
            String bookAuthor = scanner.nextLine();

            System.out.print("Enter Publication Year (e.g., 1925): ");
            int bookYear = scanner.nextInt();
            // Don't need to consume newline here as the next action is not nextLine()

            // The Book is assumed 'not issued' when first added (false)
            lib.addBook(new Book(bookId, bookTitle, bookAuthor, bookYear, false));
        } catch (InputMismatchException e) {
            System.out.println("Invalid numeric input provided during book addition. Please try again.");
            scanner.nextLine(); 
        }
    }

    
    private static void handleBookIssuing(Library lib, Scanner scanner) {
        try {
            System.out.print("Enter Book ID to issue/checkout: ");
            lib.issueBook(scanner.nextInt());
        } catch (InputMismatchException e) {
            System.out.println("Invalid Book ID format. Must be a number.");
            scanner.nextLine();
        }
    }

   
    private static void handleBookReturn(Library lib, Scanner scanner) {
        try {
            System.out.print("Enter Book ID to return: ");
            lib.returnBook(scanner.nextInt());
        } catch (InputMismatchException e) {
            System.out.println("Invalid Book ID format. Must be a number.");
            scanner.nextLine();
        }
    }
}
