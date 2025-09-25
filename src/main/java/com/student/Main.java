package com.student;


import com.student.interfaces.Borrowable;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // sample items
        lib.addItem((Borrowable) new Book("B001", "Clean Code", "Robert C. Martin"));
        lib.addItem((Borrowable) new Book("B002", "Effective Java", "Joshua Bloch"));
        lib.addItem((Borrowable) new Book("B003", "Design Patterns", "Gamma et al."));

        // sample users with inheritance
        lib.addUser(new StudentUser("U001", "Alice"));
        lib.addUser(new FacultyUser("U002", "Bob"));

        // show initial state
        lib.printInventory();
        lib.printUsers();

        // polymorphic issue/return
        lib.issueItem("U001", "B001");
        lib.issueItem("U001", "B002");
        lib.issueItem("U001", "B003");
        // 4th book should fail for StudentUser
        lib.issueItem("U001", "B002");

        // return & reissue
        lib.returnItem("U001", "B002");
        lib.issueItem("U002", "B002");

        // final state
        lib.printInventory();
        lib.printUsers();
    }
}
