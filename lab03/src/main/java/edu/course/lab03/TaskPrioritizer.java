package edu.course.lab03;

public class TaskPrioritizer {

    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("policy must not be null");
        }
        this.policy = policy;
    }

    public ProjectTask choose(ProjectTask first, ProjectTask second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("tasks must not be null");
        }
        if (policy.calculatePriority(second) > policy.calculatePriority(first)) {
            return second;
        }
        return first;
    }
}
