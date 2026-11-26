package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

// Задачи заказчика
public class TasksByCustomer implements Parameter {

    private final int customerId;

    public TasksByCustomer(int customerId) {
        this.customerId = customerId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(customerId);
    }
}
