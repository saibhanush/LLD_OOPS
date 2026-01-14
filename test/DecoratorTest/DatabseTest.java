package DecoratorTest;

import Decorator_DP.CocreteDecorators.CompressionDecorator;
import Decorator_DP.Interfaces.Database;
import Decorator_DP.Interfaces.SimpleDatabase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DatabseTest {
    private Database database = null;
    @BeforeEach
    public void setUp() {
        database = new SimpleDatabase();
    }
    @Test
    public void testBase() {
        String value = database.read();
        assertEquals("Base",value);
    }
    @Test
    public void testCompress() {
        Database compressed = new CompressionDecorator(database);
        String value = compressed.read();
        assertEquals("Base-Decompressed",value);
    }
}
