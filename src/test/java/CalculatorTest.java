import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @Test
    void additionReturnsCorrectResult() {
        Assertions.assertEquals(5, Calculator.calculate("2", "3", "+"));
        Assertions.assertEquals(10, Calculator.calculate("6", "4", "+"));
        Assertions.assertEquals(-10, Calculator.calculate("8", "-18", "+"));
    }

    @Test
    void subtractionReturnsCorrectResult() {
        Assertions.assertEquals(2, Calculator.calculate("100", "98", "-"));
    }
    @Test
    void Error(){
        Assertions.assertThrows(ArithmeticException.class, () -> Calculator.calculate("5","0","/"));
    }
}
