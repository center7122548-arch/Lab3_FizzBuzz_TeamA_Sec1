import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {

    @Test
    void multipleOf3_returnsFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    void multipleOf5_returnsBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

    @Test
    void multipleOf3And5_returnsFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

    @Test
    void otherNumbers_returnNumberAsString() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("98", FizzBuzz.convert(98));
    }

    @Test
    void generate_returns100Items() {
        assertEquals(100, FizzBuzz.generate().size());
        assertEquals("1", FizzBuzz.generate().get(0));
        assertEquals("Fizz", FizzBuzz.generate().get(2));
        assertEquals("Buzz", FizzBuzz.generate().get(99));
    }
}
