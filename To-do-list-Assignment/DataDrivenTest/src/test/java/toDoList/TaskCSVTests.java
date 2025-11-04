package toDoList;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TaskCSVTests {

    @ParameterizedTest
    @CsvFileSource(resources = "/tasks_valid.csv", numLinesToSkip = 1)
    void testValidTasksFromCSV(String name, String project, String dueDate, boolean status) {
        Task t = new Task(name, project, LocalDate.parse(dueDate), status);

        assertEquals(name, t.getName());
        assertEquals(project, t.getProject());
        assertEquals(LocalDate.parse(dueDate), t.getDueDate());
        assertEquals(status, t.getStatus());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/tasks_invalid.csv", numLinesToSkip = 1)
    void testInvalidTasksFromCSV(String name, String project, String dueDate, boolean status) {
        assertThrows(Exception.class, () -> {
            new Task(name, project, LocalDate.parse(dueDate), status);
        });
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/tasks_Edge.csv", numLinesToSkip = 1)
    void testEdgeTasksFromCSV(String name, String project, String dueDate, boolean status) {
        Task t = new Task(name, project, LocalDate.parse(dueDate), status);

        assertNotNull(t.getName());
        assertNotNull(t.getProject());
        assertNotNull(t.getDueDate());
    }
}
