package com.hcl.books_api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.hcl.books_api.entity.Book;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookService() {
        Book first = new Book(idGenerator.incrementAndGet(), "Effective Java", "Joshua Bloch");
        books.put(first.getId(), first);
    }

    public Book create(Book book) {
        Long id = idGenerator.incrementAndGet();
        Book saved = new Book(id, book.getTitle(), book.getAuthor());
        books.put(id, saved);
        return saved;
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Book findById(Long id) {
        Book book = books.get(id);
        if (book == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        return book;
    }

    public Book update(Long id, Book request) {
        if (!books.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
        Book updated = new Book(id, request.getTitle(), request.getAuthor());
        books.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        if (books.remove(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: " + id);
        }
    }

    public List<Book> searchByTitle(String title) {
        return books.values().stream()
            .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
            .toList();
    }
}
