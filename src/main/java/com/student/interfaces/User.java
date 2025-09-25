package com.student.interfaces;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Base class: demonstrates Encapsulation & Inheritance
public abstract class User {
    private final String id;
    private final String name;
    private final List<String> borrowedIds = new ArrayList<>();

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedIds() { return Collections.unmodifiableList(borrowedIds); }

    public void borrow(String itemId) { borrowedIds.add(itemId); }
    public boolean returned(String itemId) { return borrowedIds.remove(itemId); }

    // Abstraction + Polymorphism: enforce custom borrow limit for subclasses
    public abstract int getBorrowLimit();

    @Override
    public String toString() {
        return String.format("User[id=%s, name=%s, borrowed=%s]", id, name, borrowedIds);
    }
}
