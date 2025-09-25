package com.student;


import com.student.interfaces.User;

// Inheritance: FacultyUser specializes User with higher limit
public class FacultyUser extends User {
    public FacultyUser(String id, String name) {
        super(id, name);
    }
    @Override
    public int getBorrowLimit() { return 5; }
}
