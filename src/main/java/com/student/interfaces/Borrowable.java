package com.student.interfaces;

// Abstraction: defines contract for borrowable items
public interface Borrowable {
    boolean isAvailable();
    void setAvailable(boolean available);
    String getId();
    String getTitle();
}