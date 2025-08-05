import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DogJUnitTest {

    private Dog dog;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private 	final PrintStream originalOut = System.out;

    @BeforeEach
	//setUp()
	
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

    @Test
	//testClone()

    @BeforeEach
    void resetOutputStream() {
        outputStream.reset();
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}
