package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

import by.khaltura.lab5.model.TaskStatus;

// Задачи в заданном состоянии и категории (лента с фильтром)
public class TasksByStatusAndCategory implements Parameter {

    private final TaskStatus status;
    private final int categoryId;

    public TasksByStatusAndCategory(TaskStatus status, int categoryId) {
        this.status = status;
        this.categoryId = categoryId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(status.name(), categoryId);
    }
}
