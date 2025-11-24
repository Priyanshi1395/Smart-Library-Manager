
package com.library;

public class Book {
    private int id;
    private String title;
    private String author;
    private int year;
    private boolean issued;

    public Book(int id, String title, String author, int year, boolean issued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.issued = issued;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isIssued() { return issued; }

    public void issue() { this.issued = true; }
    public void returned() { this.issued = false; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + year + " | Issued: " + issued;
    }
}
