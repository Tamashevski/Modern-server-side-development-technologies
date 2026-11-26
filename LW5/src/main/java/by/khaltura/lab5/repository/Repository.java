package by.khaltura.lab5.repository;

import java.util.List;
import java.util.Optional;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.repository.specification.Parameter;

public interface Repository<T> {

    List<T> query(String sqlString, Parameter parameter) throws RepositoryException;

    Optional<T> queryForSingleResult(String sqlString, Parameter parameter) throws RepositoryException;

    List<T> findAll() throws RepositoryException;

    Integer save(T object) throws RepositoryException;

    int update(String sqlString, Parameter parameter) throws RepositoryException;
}
