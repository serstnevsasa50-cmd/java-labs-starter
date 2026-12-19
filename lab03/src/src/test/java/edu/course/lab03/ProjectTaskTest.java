package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProjectTaskTest {

    @Test
    void createsValidTask() {
        ProjectTask task = new ProjectTask("T-1", "Write docs", TaskStatus.TODO, 5);
        assertEquals("T-1", task.getId());
        assertEquals(5, task.getEstimatedHours());
        assertFalse(task.isCompleted());
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("", "a", TaskStatus.TODO, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("1", " ", TaskStatus.TODO, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("1", "a", null, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("1", "a", TaskStatus.TODO, 0));
    }

    @Test
    void changesStatusAndEstimate() {
        ProjectTask task = new ProjectTask("1", "a", TaskStatus.TODO, 2);
        task.changeStatus(TaskStatus.DONE);
        task.increaseEstimate(3);
        assertTrue(task.isCompleted());
        assertEquals(5, task.getEstimatedHours());
        assertThrows(IllegalArgumentException.class, () -> task.increaseEstimate(0));
    }
}
