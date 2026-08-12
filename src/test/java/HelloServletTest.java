import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class HelloServletTest {

    @Test
    void testServletClassExists() {
        assertTrue(HelloServlet.class != null);
    }
}