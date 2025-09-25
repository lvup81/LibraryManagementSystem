package com.student;

import com.student.interfaces.Borrowable;
import com.student.interfaces.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class LibraryManagementSystemTest {
    private Library library;
    private Book book1, book2, book3, book4;
    private StudentUser student;
    private FacultyUser faculty;

    @BeforeEach
    void setUp() {
        library = new Library();
        book1 = new Book("B001", "Clean Code", "Robert C. Martin");
        book2 = new Book("B002", "Effective Java", "Joshua Bloch");
        book3 = new Book("B003", "Design Patterns", "Gamma et al.");
        book4 = new Book("B004", "Refactoring", "Martin Fowler");
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(book3);
        library.addItem(book4);
        student = new StudentUser("U001", "Alice");
        faculty = new FacultyUser("U002", "Bob");
        library.addUser(student);
        library.addUser(faculty);
    }

    @Test
    void testAddAndFindBookAndUser() {
        Optional<Borrowable> foundBook = library.findItem("B001");
        Optional<User> foundUser = library.findUser("U001");
        assertTrue(foundBook.isPresent());
        assertEquals("Clean Code", foundBook.get().getTitle());
        assertTrue(foundUser.isPresent());
        assertEquals("Alice", foundUser.get().getName());
    }

    @Test
    void testIssueBookToStudentWithinLimit() {
        assertTrue(library.issueItem("U001", "B001"));
        assertFalse(book1.isAvailable());
        assertTrue(student.getBorrowedIds().contains("B001"));
    }

    @Test
    void testStudentBorrowLimit() {
        assertTrue(library.issueItem("U001", "B001"));
        assertTrue(library.issueItem("U001", "B002"));
        assertTrue(library.issueItem("U001", "B003"));
        // 4th book should fail
        assertFalse(library.issueItem("U001", "B004"));
    }

    @Test
    void testFacultyBorrowLimit() {
        assertTrue(library.issueItem("U002", "B001"));
        assertTrue(library.issueItem("U002", "B002"));
        assertTrue(library.issueItem("U002", "B003"));
        assertTrue(library.issueItem("U002", "B004"));
        // Faculty limit is 5, so add one more
        Book book5 = new Book("B005", "Test Driven Development", "Kent Beck");
        library.addItem(book5);
        assertTrue(library.issueItem("U002", "B005"));
        // 6th book should fail
        Book book6 = new Book("B006", "Working Effectively with Legacy Code", "Michael Feathers");
        library.addItem(book6);
        assertFalse(library.issueItem("U002", "B006"));
    }

    @Test
    void testIssueUnavailableBook() {
        assertTrue(library.issueItem("U001", "B001"));
        // Try to issue same book to faculty
        assertFalse(library.issueItem("U002", "B001"));
    }

    @Test
    void testReturnBook() {
        assertTrue(library.issueItem("U001", "B001"));
        assertFalse(book1.isAvailable() == false);
        assertTrue(library.returnItem("U001", "B001"));
        assertTrue(book1.isAvailable());
        assertFalse(student.getBorrowedIds().contains("B001"));
    }

    @Test
    void testReturnBookNotBorrowed() {
        // Try to return a book not borrowed
        assertFalse(library.returnItem("U001", "B002"));
    }

    @Test
    void testIssueInvalidUserOrBook() {
        assertFalse(library.issueItem("U999", "B001")); // invalid user
        assertFalse(library.issueItem("U001", "B999")); // invalid book
    }

    @Test
    void testReturnInvalidUserOrBook() {
        assertFalse(library.returnItem("U999", "B001")); // invalid user
        assertFalse(library.returnItem("U001", "B999")); // invalid book
    }
}

