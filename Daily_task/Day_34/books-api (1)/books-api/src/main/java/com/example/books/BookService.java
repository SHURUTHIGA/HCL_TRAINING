package com.example.books;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class BookService {
    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private int nextId = 1;

    public synchronized Book add(String title, String author) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author is required");
        }
        Book book = new Book(nextId++, title.strip(), author.strip(), true);
        books.put(book.id(), book);
        return book;
    }

    public synchronized Optional<Book> find(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public synchronized List<Book> search(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (author == null || author.isBlank()
                    || book.author().toLowerCase(Locale.ROOT).contains(author.toLowerCase(Locale.ROOT))) {
                result.add(book);
            }
        }
        return result;
    }

    public synchronized Book borrow(int id) {
        return change(id, false);
    }

    public synchronized Book giveBack(int id) {
        return change(id, true);
    }

    public synchronized boolean delete(int id) {
        Book book = books.get(id);
        if (book == null) {
            return false;
        }
        if (!book.available()) {
            throw new IllegalStateException("A borrowed book cannot be deleted");
        }
        books.remove(id);
        return true;
    }

    private Book change(int id, boolean available) {
        Book book = books.get(id);
        if (book == null) {
            throw new java.util.NoSuchElementException("Book not found");
        }
        if (book.available() == available) {
            throw new IllegalStateException(available ? "Book is not borrowed" : "Book is already borrowed");
        }
        Book updated = new Book(id, book.title(), book.author(), available);
        books.put(id, updated);
        return updated;
    }
}
