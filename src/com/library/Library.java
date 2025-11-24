
package com.library;

import java.util.ArrayList;
import java.util.List; // Using 'List' interface instead of 'ArrayList' type for the variable declaration

public class Library {

    // Initialize the collection using the List interface.
    private final List<Book> inventory = new ArrayList<>(); // Changed 'books' to 'inventory'

    /**
     * Adds a new Book object to the library inventory.
     * @param newBook The book to be added.
     */
    public void addBook(Book newBook) {
        // Checking for null before adding is a good practice that humans often include.
        if (newBook != null) {
            inventory.add(newBook);
            System.out.println("New book successfully cataloged: " + newBook.getTitle());
        } else {
            System.err.println("Error: Cannot add a null book reference.");
        }
    }

    /**
     * Attempts to check out a book based on its unique ID.
     * @param bookId The ID of the book to issue.
     */
    public void issueBook(int bookId) {
        // Find the book by iterating through the list. A human might use a slightly 
        // verbose iterator approach, or a simple enhanced for loop.
        Book targetBook = null;

        for (Book bookItem : inventory) {
            if (bookItem.getId() == bookId) {
                targetBook = bookItem; // Found the book
                break; // Exit the loop once the book is found (efficient step).
            }
        }

        
        if (targetBook == null) {
            System.out.println("💔 Book with ID " + bookId + " was not found in the inventory.");
        } else if (targetBook.isIssued()) {
            System.out.println("⚠️ Sorry, the book '" + targetBook.getTitle() + "' is already checked out.");
        } else {
            // All good to issue.
            targetBook.issue();
            System.out.println("🎉 Successfully issued: " + targetBook.getTitle());
        }
    }

    /**
     * Records the return of a book based on its ID.
     * @param bookId The ID of the book being returned.
     */
    public void returnBook(int bookId) {
        
        for (Book b : inventory) {
            if (b.getId() == bookId) {
                // Check if the book needs to be returned 
                if (b.isIssued()) {
                    b.returned(); // Call the custom returned method on the Book object
                    System.out.println("Book returned to the shelves: " + b.getTitle());
                    return; // Exit method immediately upon success.
                } else {
                    System.out.println("Error: Book '" + b.getTitle() + "' was not marked as issued.");
                    return;
                }
            }
        }
        
        // If the loop completes without finding the book
        System.out.println("No book found with ID " + bookId + " to process the return.");
    }

    
    public void showBooks() {
        System.out.println("\n*** Current Library Inventory Status (" + inventory.size() + " Total Books) ***");
        
        
        if (inventory.isEmpty()) {
            System.out.println("The library shelves are currently empty!");
            return;
        }

        for (Book bookEntry : inventory) {
            // Using the book's toString method, but prepending some formatting.
            System.out.println("  -> " + bookEntry); 
        }
        System.out.println("---------------------------------------------------------");
    }
}
