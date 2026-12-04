package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BoxTest {

    @Test
    void shouldStoreAndUpdateString() {
        Box<String> stringBox = new Box<>("Initial");
        assertEquals("Initial", stringBox.get());

        // Некомпилируемая строка: компилятор запрещает передавать int в Box<String>
        // stringBox.set(42);

        stringBox.set("Updated");
        assertEquals("Updated", stringBox.get());
    }

    @Test
    void shouldStoreAndUpdateInteger() {
        Box<Integer> intBox = new Box<>(10);
        assertEquals(10, intBox.get());

        intBox.set(99);
        assertEquals(99, intBox.get());
    }
}
