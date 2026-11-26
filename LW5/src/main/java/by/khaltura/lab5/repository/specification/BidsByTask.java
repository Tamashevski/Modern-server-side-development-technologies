package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

// Отклики на задачу
public class BidsByTask implements Parameter {

    private final int taskId;

    public BidsByTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(taskId);
    }
}
