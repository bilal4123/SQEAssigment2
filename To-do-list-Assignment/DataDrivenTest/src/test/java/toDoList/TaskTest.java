package toDoList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.DateTimeException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    private Task task;

    @BeforeEach
    public void setUp() {
        task = new Task();
    }

    @Test
    public void testSetName_ValidName() {
        task.setName("Finish report");
        assertEquals("Finish report", task.getName());
    }

    @Test
    public void testSetName_EmptyThrowsException() {
        Exception exception = assertThrows(NullPointerException.class, () -> {
            task.setName("   ");
        });
        assertEquals("Name can't be empty.", exception.getMessage());
    }

    @Test
    public void testSetProject_Valid() {
        task.setProject("Work");
        assertEquals("Work", task.getProject());
    }

    @Test
    public void testSetDueDate_ValidDate() {
        LocalDate futureDate = LocalDate.now().plusDays(5);
        task.setDueDate(futureDate);
        assertEquals(futureDate, task.getDueDate());
    }

    @Test
    public void testSetDueDate_PastDateThrowsException() {
        LocalDate pastDate = LocalDate.now().minusDays(3);
        Exception exception = assertThrows(DateTimeException.class, () -> {
            task.setDueDate(pastDate);
        });
        assertEquals("You entered the date in the past!", exception.getMessage());
    }

    @Test
    public void testGetStatus_DefaultFalse() {
        assertFalse(task.getStatus());
    }

    @Test
    public void testMarkAsDone_ChangesStatus() {
        task.markAsDone();
        assertTrue(task.getStatus());
    }

    @Test
    public void testToString_ContainsAllFields() {
        task.setName("Test Task");
        task.setProject("Personal");
        task.setDueDate(LocalDate.now().plusDays(2));
        task.markAsDone();

        String output = task.toString();
        assertTrue(output.contains("TASK: Test Task"));
        assertTrue(output.contains("PROJECT: Personal"));
        assertTrue(output.contains("STATUS: Done"));
    }
}
