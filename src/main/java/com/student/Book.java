package com.student;

import com.student.interfaces.Borrowable;

// Inheritance + Encapsulation: Book implements Borrowable
public class Book implements Borrowable {
    private final String id;
    private final String title;
    private final String author;
    private boolean available;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    @Override
    public String getId() { return id; }
    @Override
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    @Override
    public boolean isAvailable() { return available; }
    @Override
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("Book[id=%s, title=%s, author=%s, available=%s]", id, title, author, available);
    }
}
