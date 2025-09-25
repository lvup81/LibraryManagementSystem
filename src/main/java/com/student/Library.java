package com.student;


import com.student.interfaces.Borrowable;
import com.student.interfaces.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// Aggregation: Library manages Users and Books
public class Library {
    private final Map<String, Borrowable> items = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();

    public void addItem(Borrowable item) { items.put(item.getId(), item); }
    public void addUser(User user) { users.put(user.getId(), user); }

    public Optional<Borrowable> findItem(String id) { return Optional.ofNullable(items.get(id)); }
    public Optional<User> findUser(String id) { return Optional.ofNullable(users.get(id)); }

    public boolean issueItem(String userId, String itemId) {
        User user = users.get(userId);
        Borrowable item = items.get(itemId);
        if (user == null || item == null) {
            System.out.println("Issue failed: invalid user or item id.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Issue failed: item not available.");
            return false;
        }
        if (user.getBorrowedIds().size() >= user.getBorrowLimit()) {
            System.out.printf("Issue failed: %s reached borrow limit (%d).%n", user.getName(), user.getBorrowLimit());
            return false;
        }

        item.setAvailable(false);
        user.borrow(itemId);
        System.out.printf("Issued '%s' to %s.%n", item.getTitle(), user.getName());
        return true;
    }

    public boolean returnItem(String userId, String itemId) {
        User user = users.get(userId);
        Borrowable item = items.get(itemId);
        if (user == null || item == null) {
            System.out.println("Return failed: invalid user or item id.");
            return false;
        }
        if (!user.getBorrowedIds().contains(itemId)) {
            System.out.println("Return failed: this user did not borrow the item.");
            return false;
        }

        boolean removed = user.returned(itemId);
        if (removed) {
            item.setAvailable(true);
            System.out.printf("'%s' returned by %s.%n", item.getTitle(), user.getName());
            return true;
        }
        return false;
    }

    public void printInventory() {
        System.out.println("--- Library Inventory ---");
        items.values().forEach(System.out::println);
    }

    public void printUsers() {
        System.out.println("--- Users ---");
        users.values().forEach(System.out::println);
    }
}