package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

// Поиск записи по идентификатору (задача, отклик)
public class EntityById implements Parameter {

    private final int id;

    public EntityById(int id) {
        this.id = id;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(id);
    }
}
