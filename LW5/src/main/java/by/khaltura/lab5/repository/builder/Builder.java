package by.khaltura.lab5.repository.builder;

import java.sql.ResultSet;

import by.khaltura.lab5.exception.RepositoryException;

// Строитель: создаёт объект модели из текущей строки ResultSet
public interface Builder<T> {

    T build(ResultSet resultSet) throws RepositoryException;
}
