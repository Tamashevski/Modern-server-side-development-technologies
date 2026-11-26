package by.khaltura.lab5.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Task;
import by.khaltura.lab5.model.TaskStatus;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.repository.SQLHelper;
import by.khaltura.lab5.repository.TaskRepository;
import by.khaltura.lab5.repository.specification.EntityById;
import by.khaltura.lab5.repository.specification.TaskModeration;
import by.khaltura.lab5.repository.specification.TaskStatusChange;
import by.khaltura.lab5.repository.specification.TasksByCustomer;
import by.khaltura.lab5.repository.specification.TasksByStatus;
import by.khaltura.lab5.repository.specification.TasksByStatusAndCategory;

// Правила работы с задачами: лента, создание, модерация, отмена, завершение
public class TaskService {

    private final TaskRepository taskRepository = new TaskRepository();
    private final CategoryService categoryService = new CategoryService();

    // Лента: только опубликованные задачи, при необходимости – одной категории
    public List<Task> feed(Integer categoryId) throws ServiceException {
        try {
            return categoryId == null
                    ? taskRepository.query(SQLHelper.SQL_GET_TASKS_BY_STATUS, new TasksByStatus(TaskStatus.PUBLISHED))
                    : taskRepository.query(SQLHelper.SQL_GET_TASKS_BY_STATUS_AND_CATEGORY,
                            new TasksByStatusAndCategory(TaskStatus.PUBLISHED, categoryId));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки ленты", e);
        }
    }

    public Task findById(int taskId) throws ServiceException, IncorrectDataException {
        try {
            return taskRepository.queryForSingleResult(SQLHelper.SQL_GET_TASK_BY_ID, new EntityById(taskId))
                    .orElseThrow(() -> new IncorrectDataException("Задача не найдена"));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки задачи", e);
        }
    }

    // Неопубликованную задачу видят только её автор и администратор
    public Task findVisible(int taskId, User user) throws ServiceException, IncorrectDataException {
        Task task = findById(taskId);
        boolean hidden = task.getStatus() == TaskStatus.DRAFT || task.getStatus() == TaskStatus.PENDING_MODERATION;
        boolean allowed = user != null && (user.isAdmin() || user.getId() == task.getCustomerId());
        if (hidden && !allowed) {
            throw new IncorrectDataException("Задача не найдена");
        }
        return task;
    }

    public List<Task> byCustomer(User customer) throws ServiceException {
        try {
            return taskRepository.query(SQLHelper.SQL_GET_TASKS_BY_CUSTOMER, new TasksByCustomer(customer.getId()));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки задач", e);
        }
    }

    public List<Task> moderationQueue() throws ServiceException {
        try {
            return taskRepository.query(SQLHelper.SQL_GET_TASKS_BY_STATUS, new TasksByStatus(TaskStatus.PENDING_MODERATION));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки очереди модерации", e);
        }
    }

    // Новая задача сразу отправляется на модерацию
    public int create(User customer, int categoryId, String title, String description,
                      BigDecimal budget, LocalDate deadline, String location)
            throws ServiceException, IncorrectDataException {
        if (!categoryService.exists(categoryId)) {
            throw new IncorrectDataException("Выбранная категория не существует");
        }
        Task task = new Task(customer.getId(), categoryId, title, description, budget, deadline, location);
        try {
            return taskRepository.save(task);
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка сохранения задачи", e);
        }
    }

    private Task own(int taskId, User customer) throws ServiceException, IncorrectDataException {
        Task task = findById(taskId);
        if (task.getCustomerId() != customer.getId()) {
            throw new IncorrectDataException("Это не ваша задача");
        }
        return task;
    }

    static void checkTransition(Task task, TaskStatus target) throws IncorrectDataException {
        if (!task.getStatus().canMoveTo(target)) {
            throw new IncorrectDataException("Переход задачи из состояния «" + task.getStatus().getTitle()
                    + "» в «" + target.getTitle() + "» недопустим");
        }
    }

    private void changeStatus(int taskId, TaskStatus status) throws ServiceException {
        try {
            taskRepository.update(SQLHelper.SQL_UPDATE_TASK_STATUS, new TaskStatusChange(status, taskId));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка изменения задачи", e);
        }
    }

    // Возвращённый модератором черновик заказчик отправляет повторно
    public void resubmit(int taskId, User customer) throws ServiceException, IncorrectDataException {
        Task task = own(taskId, customer);
        checkTransition(task, TaskStatus.PENDING_MODERATION);
        changeStatus(taskId, TaskStatus.PENDING_MODERATION);
    }

    // Отменить можно, пока исполнитель не выбран; ожидающие отклики отклоняются
    public void cancel(int taskId, User customer) throws ServiceException, IncorrectDataException {
        Task task = own(taskId, customer);
        checkTransition(task, TaskStatus.CANCELLED);
        try {
            taskRepository.cancelTask(taskId);
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка отмены задачи", e);
        }
    }

    public void complete(int taskId, User customer) throws ServiceException, IncorrectDataException {
        Task task = own(taskId, customer);
        checkTransition(task, TaskStatus.COMPLETED);
        changeStatus(taskId, TaskStatus.COMPLETED);
    }

    // Модерация: опубликовать или вернуть в черновик с обязательной причиной
    public void moderate(int taskId, boolean approve, String comment) throws ServiceException, IncorrectDataException {
        Task task = findById(taskId);
        if (task.getStatus() != TaskStatus.PENDING_MODERATION) {
            throw new IncorrectDataException("Задача не находится на модерации");
        }
        if (!approve && (comment == null || comment.isBlank())) {
            throw new IncorrectDataException("Укажите причину возврата задачи");
        }
        TaskStatus target = approve ? TaskStatus.PUBLISHED : TaskStatus.DRAFT;
        checkTransition(task, target);
        try {
            taskRepository.update(SQLHelper.SQL_MODERATE_TASK,
                    new TaskModeration(target, approve ? null : comment.trim(), taskId));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка модерации", e);
        }
    }
}
