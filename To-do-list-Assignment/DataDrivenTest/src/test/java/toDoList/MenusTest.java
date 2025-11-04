package toDoList;

import org.junit.jupiter.api.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MenusTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(System.out);
    }

    @Test
    void testMainMenuDisplaysCorrectText() {
        Menus.mainMenu(3, 5);
        String printed = output.toString();
        assertTrue(printed.contains("Welcome to ToDoListy"));
        assertTrue(printed.contains("You have 5 tasks todo"));
    }

    @Test
    void testShowEditTaskMenuContainsCorrectOptions() {
        Menus.showEditTaskMenu();
        String printed = output.toString();
        assertTrue(printed.contains("Edit Task's Name"));
        assertTrue(printed.contains("Edit Task's Project"));
    }

    @Test
    void testShowListMenuHasValidOptions() {
        Menus.showListMenu();
        String printed = output.toString();
        assertTrue(printed.contains("Show List by Due Date"));
        assertTrue(printed.contains("Show List by Project"));
    }
}
