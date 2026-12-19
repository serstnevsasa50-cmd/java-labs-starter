package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("task must not be null");
        }
        return switch (task.getStatus()) {
            case IN_PROGRESS -> 3;
            case REVIEW -> 2;
            case TODO -> 1;
            case DONE -> 0;
        };
    }
}
