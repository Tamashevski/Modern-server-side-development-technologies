package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

import by.khaltura.lab5.model.TaskStatus;

// Смена состояния задачи
public class TaskStatusChange implements Parameter {

    private final TaskStatus status;
    private final int taskId;

    public TaskStatusChange(TaskStatus status, int taskId) {
        this.status = status;
        this.taskId = taskId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(status.name(), taskId);
    }
}
