package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

// Отклики исполнителя
public class BidsByExecutor implements Parameter {

    private final int executorId;

    public BidsByExecutor(int executorId) {
        this.executorId = executorId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(executorId);
    }
}
