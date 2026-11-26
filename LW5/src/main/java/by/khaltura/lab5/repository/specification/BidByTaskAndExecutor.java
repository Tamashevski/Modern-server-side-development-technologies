package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

public class BidByTaskAndExecutor implements Parameter {

    private final int taskId;
    private final int executorId;

    public BidByTaskAndExecutor(int taskId, int executorId) {
        this.taskId = taskId;
        this.executorId = executorId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(taskId, executorId);
    }
}
