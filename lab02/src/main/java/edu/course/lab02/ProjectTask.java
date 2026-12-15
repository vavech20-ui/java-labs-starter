package edu.course.lab02;

public final class ProjectTask {

    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours) {
        this.id = requireText(id, "id");
        this.title = requireText(title, "title");
        if (status == null) {
            throw new IllegalArgumentException("status не может быть null");
        }
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Оценка часов должна быть положительной");
        }
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " не может быть null или пустым");
        }
        return value;
    }

    public void changeStatus(TaskStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Новый статус не может быть null");
        }
        this.status = newStatus;
    }

    public boolean isCompleted() {
        return status == TaskStatus.DONE;
    }

    public void increaseEstimate(int extraHours) {
        if (extraHours <= 0) {
            throw new IllegalArgumentException("Добавляемые часы должны быть положительными");
        }
        estimatedHours += extraHours;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }
    public int getEstimatedHours() { return estimatedHours; }
}