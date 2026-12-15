package edu.course.lab02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProjectTaskTest {

    @Test
    void createsValidTask() {
        ProjectTask task = new ProjectTask("T-1", "Write report", 5);
        assertEquals("T-1", task.getId());
        assertEquals("Write report", task.getTitle());
        assertEquals(TaskStatus.NEW, task.getStatus());
        assertEquals(5, task.getEstimatedHours());
        assertFalse(task.isCompleted());
    }

    @Test
    void rejectsNullId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask(null, "Title", 1));
    }

    @Test
    void rejectsBlankId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("  ", "Title", 1));
    }

    @Test
    void rejectsNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", null, 1));
    }

    @Test
    void rejectsEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", "", 1));
    }

    @Test
    void rejectsNegativeEstimate() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", "Title", -1));
    }

    @Test
    void changeStatusUpdatesStatus() {
        ProjectTask task = new ProjectTask("T-1", "Title", 3);
        task.changeStatus(TaskStatus.IN_PROGRESS);
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
        assertFalse(task.isCompleted());
    }

    @Test
    void doneStatusMeansCompleted() {
        ProjectTask task = new ProjectTask("T-1", "Title", 3);
        task.changeStatus(TaskStatus.DONE);
        assertTrue(task.isCompleted());
    }

    @Test
    void changeStatusRejectsNull() {
        ProjectTask task = new ProjectTask("T-1", "Title", 3);
        assertThrows(IllegalArgumentException.class, () -> task.changeStatus(null));
        assertEquals(TaskStatus.NEW, task.getStatus());
    }

    @Test
    void increaseEstimateAddsHours() {
        ProjectTask task = new ProjectTask("T-1", "Title", 3);
        task.increaseEstimate(4);
        assertEquals(7, task.getEstimatedHours());
    }

    @Test
    void increaseEstimateRejectsZeroAndNegative() {
        ProjectTask task = new ProjectTask("T-1", "Title", 3);
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimate(0));
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimate(-2));
        assertEquals(3, task.getEstimatedHours());
    }

    @Test
    void increaseEstimateDetectsOverflow() {
        ProjectTask task = new ProjectTask("T-1", "Title", Integer.MAX_VALUE);
        assertThrows(ArithmeticException.class, () -> task.increaseEstimate(1));
        assertEquals(Integer.MAX_VALUE, task.getEstimatedHours());
    }
}
