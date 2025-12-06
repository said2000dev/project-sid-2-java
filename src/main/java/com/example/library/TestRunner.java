package com.example.library;

public class TestRunner {
    public static void main(String[] args) {
        int failures = 0;

        System.out.println("Running lightweight tests...");

        if (!testAddAndFindBook()) {
            System.out.println("testAddAndFindBook: FAILED");
            failures++;
        } else {
            System.out.println("testAddAndFindBook: PASSED");
        }

        if (!testRemoveBookById()) {
            System.out.println("testRemoveBookById: FAILED");
            failures++;
        } else {
            System.out.println("testRemoveBookById: PASSED");
        }

        if (failures == 0) {
            System.out.println("ALL TESTS PASSED");
            System.exit(0);
        } else {
            System.out.println(failures + " TEST(S) FAILED");
            System.exit(2);
        }
    }

    private static boolean testAddAndFindBook() {
        Library lib = new Library();
        Book book = new Book("b1", "Test Driven Development", "Kent Beck");
        lib.addBook(book);
        return lib.findByTitle("Test Driven Development").isPresent();
    }

    private static boolean testRemoveBookById() {
        Library lib = new Library();
        Book book = new Book("b2", "Refactoring", "Martin Fowler");
        lib.addBook(book);
        boolean removed = lib.removeBookById("b2");
        boolean notFound = !lib.findByTitle("Refactoring").isPresent();
        return removed && notFound;
    }
}
