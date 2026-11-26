package by.khaltura.lab5.repository.specification;

import java.util.List;

// Спецификация параметров запроса: список значений для знаков «?» в SQL по порядку.
// Каждая реализация описывает один вид выборки или изменения
public interface Parameter {

    List<Object> getParameters();
}
