package by.khaltura.lab5.service;

import java.util.List;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Category;
import by.khaltura.lab5.repository.CategoryRepository;

public class CategoryService {

    private final CategoryRepository categoryRepository = new CategoryRepository();

    public List<Category> findAll() throws ServiceException {
        try {
            return categoryRepository.findAll();
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки категорий", e);
        }
    }

    public boolean exists(int categoryId) throws ServiceException {
        return findAll().stream().anyMatch(c -> c.getId() == categoryId);
    }
}
