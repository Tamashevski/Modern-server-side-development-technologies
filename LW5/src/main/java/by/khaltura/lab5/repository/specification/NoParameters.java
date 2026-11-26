package by.khaltura.lab5.repository.specification;

import java.util.Collections;
import java.util.List;

// Запрос без параметров (например, все категории)
public class NoParameters implements Parameter {

    @Override
    public List<Object> getParameters() {
        return Collections.emptyList();
    }
}
