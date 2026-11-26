package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

import by.khaltura.lab5.model.TaskStatus;

// Задачи в заданном состоянии (лента опубликованных, очередь модерации)
public class TasksByStatus implements Parameter {

    private final TaskStatus status;

    public TasksByStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(status.name());
    }
}
