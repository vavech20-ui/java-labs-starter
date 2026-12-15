package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    private ProjectTask validTask() {
        return new ProjectTask("T-1", "Реализовать модуль", TaskStatus.NEW, 8);
    }

    @Test
    void createsValidTask() {
        ProjectTask task = validTask();
        assertEquals("T-1", task.getId());
        assertEquals("Реализовать модуль", task.getTitle());
        assertEquals(TaskStatus.NEW, task.getStatus());
        assertEquals(8, task.getEstimatedHours());
        assertFalse(task.isCompleted());
    }

    @Test
    void changeStatusMakesTaskCompleted() {
        ProjectTask task = validTask();
        task.changeStatus(TaskStatus.DONE);
        assertTrue(task.isCompleted());
        assertEquals(TaskStatus.DONE, task.getStatus());
    }

    @Test
    void increaseEstimateAddsHours() {
        ProjectTask task = validTask();
        task.increaseEstimate(4);
        assertEquals(12, task.getEstimatedHours());
    }

    @Test
    void rejectsNullId() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask(null, "Title", TaskStatus.NEW, 5));
    }

    @Test
    void rejectsBlankId() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("   ", "Title", TaskStatus.NEW, 5));
    }

    @Test
    void rejectsNullTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("T-1", null, TaskStatus.NEW, 5));
    }

    @Test
    void rejectsEmptyTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("T-1", "", TaskStatus.NEW, 5));
    }

    @Test
    void rejectsNullStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("T-1", "Title", null, 5));
    }

    @Test
    void rejectsZeroHours() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("T-1", "Title", TaskStatus.NEW, 0));
    }

    @Test
    void rejectsNegativeHours() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProjectTask("T-1", "Title", TaskStatus.NEW, -3));
    }

    @Test
    void rejectsNullNewStatus() {
        ProjectTask task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.changeStatus(null));
        assertEquals(TaskStatus.NEW, task.getStatus()); // состояние цело
    }

    @Test
    void rejectsNonPositiveIncrease() {
        ProjectTask task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimate(0));
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimate(-2));
        assertEquals(8, task.getEstimatedHours()); // состояние цело
    }
}