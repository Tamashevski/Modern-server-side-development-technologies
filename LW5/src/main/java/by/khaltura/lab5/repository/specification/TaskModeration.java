package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

import by.khaltura.lab5.model.TaskStatus;

// Решение модератора: новое состояние и комментарий
public class TaskModeration implements Parameter {

    private final TaskStatus status;
    private final String comment;
    private final int taskId;

    public TaskModeration(TaskStatus status, String comment, int taskId) {
        this.status = status;
        this.comment = comment;
        this.taskId = taskId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(status.name(), comment, taskId);
    }
}
