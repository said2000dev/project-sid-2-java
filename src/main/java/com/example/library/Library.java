package com.example.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public synchronized void addBook(Book book) {
        books.add(book);
    }

    public synchronized boolean removeBookById(String id) {
        return books.removeIf(b -> b.getId().equals(id));
    }

    public synchronized List<Book> listBooks() {
        return Collections.unmodifiableList(new ArrayList<>(books));
    }

    public synchronized Optional<Book> findByTitle(String title) {
        return books.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).findFirst();
    }
}
