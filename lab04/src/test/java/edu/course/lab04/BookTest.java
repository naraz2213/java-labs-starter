package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BookTest {

    @Test
    void equalBooksWithSameIsbnFindSameValueInMap() {
        Book placed = new Book("978-3-16-148410-0", "Effective Java");
        Book lookup = new Book("978-3-16-148410-0", "Effective Java (другое издание)");

        Map<Book, String> shelf = new HashMap<>();
        shelf.put(placed, "полка-A");

        assertEquals("полка-A", shelf.get(lookup));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("978-0-13-468599-1", "Clean Code");
        Book second = new Book("978-0-201-63361-0", "Design Patterns");

        assertNotEquals(first, second);
        assertFalse(first.equals(second));
    }

    @Test
    void equalsReturnsFalseForNullOrOtherType() {
        Book book = new Book("111", "Some title");

        assertFalse(book.equals(null));
        assertFalse(book.equals("не книга"));
    }
}