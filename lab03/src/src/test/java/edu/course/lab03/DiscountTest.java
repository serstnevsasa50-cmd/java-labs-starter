package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DiscountTest {

    @Test
    void noDiscountReturnsOriginalPrice() {
        assertEquals(100.0, new NoDiscount().apply(100.0), 1e-9);
    }

    @Test
    void noDiscountRejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new NoDiscount().apply(-1));
    }

    @Test
    void percentDiscountAppliesTwentyPercent() {
        assertEquals(80.0, new PercentDiscount(20).apply(100.0), 1e-9);
    }

    @Test
    void percentDiscountRejectsInvalidPercent() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
    }

    @Test
    void percentDiscountRejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(10).apply(-5));
    }

    @Test
    void calculatorWorksWithReplacedPolicy() {
        double price = 200.0;
        PriceCalculator plain = new PriceCalculator(new NoDiscount());
        PriceCalculator discounted = new PriceCalculator(new PercentDiscount(50));
        assertEquals(200.0, plain.calculate(price), 1e-9);
        assertEquals(100.0, discounted.calculate(price), 1e-9);
    }

    @Test
    void calculatorRejectsNullPolicy() {
        assertThrows(IllegalArgumentException.class, () -> new PriceCalculator(null));
    }
}
