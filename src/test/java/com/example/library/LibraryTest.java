package com.example.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void addAndFindBook() {
        Library lib = new Library();
        Book book = new Book("b1", "Test Driven Development", "Kent Beck");
        lib.addBook(book);

        assertTrue(lib.findByTitle("Test Driven Development").isPresent());
    }

    @Test
    public void removeBookById() {
        Library lib = new Library();
        Book book = new Book("b2", "Refactoring", "Martin Fowler");
        lib.addBook(book);

        assertTrue(lib.removeBookById("b2"));
        assertFalse(lib.findByTitle("Refactoring").isPresent());
    }
}
