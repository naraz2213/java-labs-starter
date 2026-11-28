package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceCalculatorTest {

    // --- NoDiscount ---

    @Test
    void noDiscountReturnsOriginalPrice() {
        DiscountPolicy policy = new NoDiscount();
        assertEquals(100.0, policy.apply(100.0), 1e-9);
        assertEquals(42.5, policy.apply(42.5), 1e-9);
    }

    @Test
    void noDiscountRejectsNegativePrice() {
        DiscountPolicy policy = new NoDiscount();
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-1.0));
    }

    // --- PercentDiscount ---

    @Test
    void percentDiscount20Off100Gives80() {
        DiscountPolicy policy = new PercentDiscount(20);
        assertEquals(80.0, policy.apply(100.0), 1e-9);
    }

    @Test
    void percentDiscountRejectsOutOfRangePercent() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
    }

    @Test
    void percentDiscountRejectsNegativePrice() {
        DiscountPolicy policy = new PercentDiscount(10);
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-5.0));
    }

    // --- Заменяемость политик ---

    @Test
    void calculatorSupportsPolicyReplacement() {
        PriceCalculator calculator = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculator.calculate(100.0), 1e-9);

        calculator = new PriceCalculator(new PercentDiscount(25));
        assertEquals(75.0, calculator.calculate(100.0), 1e-9);
    }
}