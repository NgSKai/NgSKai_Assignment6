import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BirdJUnitTest {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
        System.setOut(new PrintStream(outputStream));
    }

    @Test
	//testMove()

    @Test
	//testMakeSound()

    @Test
	//testGetName()

    @Test
	//testGetAge()

    @Test
	//testEquals()

    @Test
	//testToString()

    @BeforeEach
    void resetOutputStream() {
        outputStream.reset();
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}
