package com.example.books;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class BookServiceTest {
    private final BookService service = new BookService();

    @Test
    void addedBookCanBeFoundAndBorrowed() {
        Book book = service.add("Emma", "Austen");

        assertEquals(book, service.find(book.id()).orElseThrow());
        assertFalse(service.borrow(book.id()).available());
    }
}
