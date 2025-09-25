package com.student;

import com.student.interfaces.User;

// Inheritance: StudentUser specializes User
public class StudentUser extends User {
    public StudentUser(String id, String name) {
        super(id, name);
    }
    @Override
    public int getBorrowLimit() { return 3; }
}