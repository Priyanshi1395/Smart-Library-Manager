
package com.library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
        System.out.println("Book added: " + b.getTitle());
    }

    public void issueBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && !b.isIssued()) {
                b.issue();
                System.out.println("Book issued: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && b.isIssued()) {
                b.returned();
                System.out.println("Book returned: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book is not issued.");
    }

    public void showBooks() {
        System.out.println("--- Library Books ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }
}
