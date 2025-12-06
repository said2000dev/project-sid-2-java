package com.example.library;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book("1", "Effective Java", "Joshua Bloch"));
        lib.addBook(new Book("2", "Clean Code", "Robert C. Martin"));

        System.out.println("Library contents:");
        lib.listBooks().forEach(System.out::println);

        System.out.println("Looking for 'Clean Code':");
        lib.findByTitle("Clean Code").ifPresentOrElse(
                b -> System.out.println("Found: " + b),
                () -> System.out.println("Not found")
        );
    }
}
