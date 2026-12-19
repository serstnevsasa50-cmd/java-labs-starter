package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TaskPrioritizerTest {

    private final ProjectTask big = new ProjectTask("1", "Big", TaskStatus.TODO, 20);
    private final ProjectTask small = new ProjectTask("2", "Small", TaskStatus.IN_PROGRESS, 3);

    @Test
    void effortPolicyReturnsEstimatedHours() {
        assertEquals(20, new EffortPriorityPolicy().calculatePriority(big));
    }

    @Test
    void effortPolicyPrefersLargerTask() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        assertSame(big, prioritizer.choose(big, small));
        assertSame(big, prioritizer.choose(small, big));
    }

    @Test
    void effortPolicyRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> new EffortPriorityPolicy().calculatePriority(null));
    }

    @Test
    void statusPolicyRanksStatuses() {
        StatusPriorityPolicy policy = new StatusPriorityPolicy();
        assertEquals(3, policy.calculatePriority(small));
        assertEquals(1, policy.calculatePriority(big));
        big.changeStatus(TaskStatus.DONE);
        assertEquals(0, policy.calculatePriority(big));
    }

    @Test
    void statusPolicyPrefersInProgressTask() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        assertSame(small, prioritizer.choose(big, small));
    }

    @Test
    void policyCanBeReplacedWithoutChangingPrioritizer() {
        ProjectTask a = new ProjectTask("1", "A", TaskStatus.TODO, 20);
        ProjectTask b = new ProjectTask("2", "B", TaskStatus.IN_PROGRESS, 3);
        assertSame(a, new TaskPrioritizer(new EffortPriorityPolicy()).choose(a, b));
        assertSame(b, new TaskPrioritizer(new StatusPriorityPolicy()).choose(a, b));
    }

    @Test
    void prioritizerRejectsNulls() {
        assertThrows(IllegalArgumentException.class, () -> new TaskPrioritizer(null));
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        assertThrows(IllegalArgumentException.class, () -> prioritizer.choose(null, big));
    }
}
