
package com.library;

public class Book {
    
    private int bookId; 
    private String title;
    private String authorName; 
    private int publicationYear; 
    private boolean isCurrentlyIssued; 

    /**
     * Constructs a new Book object.
     * @param bookId 
     * @param title 
     * @param authorName 
     * @param publicationYear 
     * @param isCurrentlyIssued 
     */
    public Book(int bookId, String title, String authorName, int publicationYear, boolean isCurrentlyIssued) {
       
        this.bookId = bookId;
        this.title = title;
        this.authorName = authorName;
        this.publicationYear = publicationYear;
        this.isCurrentlyIssued = isCurrentlyIssued;
    }

   
    public int getId() { return bookId; }

    public String getTitle() {
    
        return title ;
    }

    public String getAuthor() { return authorName; }
    
    // Explicitly using 'get' here for consistency, but the formatting is on a new line.
    public int getPublicationYear() {
        return publicationYear;
    }

    // Using the 'is' convention, which is standard, but the implementation is verbose.
    public boolean isIssued() {
        return this.isCurrentlyIssued; 
    }

    
    public void issue() {
        // Simple one-liner for a simple action.
        isCurrentlyIssued = true; 
    }
    
    /**
     * Marks the book as returned (checked in).
     */
    public void returned() {

        if (isCurrentlyIssued) {
            isCurrentlyIssued = false; 
        }
    }

    
    @Override
    public String toString() {
        
        return String.format("%d | Title: %s | Author: %s | Year: %d | Status: %s",
                             bookId, 
                             title, 
                             authorName, 
                             publicationYear, 
                             isCurrentlyIssued ? "Issued" : "Available");
    }
}
