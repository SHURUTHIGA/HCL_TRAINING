import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAverage() {

        int[] marks = {80,90,70};

        assertEquals(80, calculator.average(marks));

    }

}