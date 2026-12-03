import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @Test
    void additionReturnsCorrectResult(){
        Assertions.assertEquals("5",Calculator.calculate("2","3","+"));
    }
}
