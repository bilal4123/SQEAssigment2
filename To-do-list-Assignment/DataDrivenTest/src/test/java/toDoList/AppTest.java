package toDoList;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testFileNameNotNull() {
        assertNotNull(App.filename);
    }

    @Test
    void testFileNameEndsWithObj() {
        assertTrue(App.filename.endsWith(".obj"));
    }

    @Test
    void testMainRunsWithoutException() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
