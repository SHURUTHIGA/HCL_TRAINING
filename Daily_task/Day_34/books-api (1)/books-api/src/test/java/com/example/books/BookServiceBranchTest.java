package com.example.books;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BookServiceBranchTest {
    private final BookService service = new BookService();

    @ParameterizedTest
    @CsvSource(value = {"null,A", "' ',A", "T,null", "T,' '"}, nullValues = "null")
    void blankFieldsAreRejected(String title, String author) {
        assertThrows(IllegalArgumentException.class, () -> service.add(title, author));
    }

    @ParameterizedTest
    @CsvSource(value = {"null,2", "' ',2", "AUST,1", "nobody,0"}, nullValues = "null")
    void searchFiltersByAuthor(String author, int matches) {
        service.add("Emma", "Austen");
        service.add("Dracula", "Stoker");

        assertEquals(matches, service.search(author).size());
    }

    @Test
    void borrowAndReturnRules() {
        int id = service.add("Emma", "Austen").id();

        assertThrows(IllegalStateException.class, () -> service.giveBack(id));
        service.borrow(id);
        assertThrows(IllegalStateException.class, () -> service.borrow(id));
        assertTrue(service.giveBack(id).available());
        assertThrows(NoSuchElementException.class, () -> service.borrow(99));
    }

    @Test
    void deleteRules() {
        int id = service.add("Emma", "Austen").id();
        service.borrow(id);

        assertThrows(IllegalStateException.class, () -> service.delete(id));
        service.giveBack(id);
        assertTrue(service.delete(id));
        assertFalse(service.delete(id));
    }
}
