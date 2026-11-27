import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalTest {
    @Test
    void addReturnsSum() {
        assertEquals(14.0, cal.add(12, 4));
    }

    @Test
    void subtractReturnsDifference() {
        assertEquals(8.0, cal.subtract(12, 4));
    }

    @Test
    void multiplyReturnsProduct() {
        assertEquals(48.0, cal.multiply(12, 4));
    }

    @Test
    void divideReturnsQuotient() {
        assertEquals(3.0, cal.divide(12, 4));
    }

    @Test
    void divideByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> cal.divide(12, 0));
    }
}
