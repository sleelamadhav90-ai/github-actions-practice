
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
 
    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();

        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    public void testSubtraction() {
        Calculator calculator = new Calculator();

        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    public void testNegativeNumbers() {
        Calculator calculator = new Calculator();

        assertEquals(-2, calculator.add(-5, 3));
    }
}
