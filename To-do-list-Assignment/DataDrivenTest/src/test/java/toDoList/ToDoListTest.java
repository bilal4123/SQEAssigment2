package toDoList;

import org.junit.jupiter.api.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ToDoListTest {

    private ToDoList list;
    private Task task1;
    private Task task2;

    @BeforeEach
    void setUp() {
        list = new ToDoList();
        task1 = new Task("Study", "School", LocalDate.now().plusDays(1), false);
        task2 = new Task("Shop", "Home", LocalDate.now().plusDays(2), false);
        list.getToDoList().add(task1);
        list.getToDoList().add(task2);
    }

    @Test
    void testAddTaskIncreasesListSize() {
        int before = list.getToDoList().size();
        Task t = new Task("Workout", "Gym", LocalDate.now().plusDays(3), false);
        list.getToDoList().add(t);
        assertEquals(before + 1, list.getToDoList().size());
    }

    @Test
    void testRemoveTaskByName() {
        list.getToDoList().remove(task1);
        assertFalse(list.getToDoList().contains(task1));
    }

    @Test
    void testCompletedTasksCount() {
        task1.markAsDone();
        assertEquals(1, list.completedTasksCount());
    }

    @Test
    void testNotCompletedTasksCount() {
        assertEquals(2, list.notCompletedTasksCount());
    }

    @Test
    void testMarkTaskAsDoneChangesStatus() {
        task1.markAsDone();
        assertTrue(task1.getStatus());
    }
}
