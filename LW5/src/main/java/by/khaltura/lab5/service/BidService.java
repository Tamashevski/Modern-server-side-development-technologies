package by.khaltura.lab5.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Bid;
import by.khaltura.lab5.model.BidStatus;
import by.khaltura.lab5.model.Task;
import by.khaltura.lab5.model.TaskStatus;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.repository.BidRepository;
import by.khaltura.lab5.repository.SQLHelper;
import by.khaltura.lab5.repository.specification.BidByTaskAndExecutor;
import by.khaltura.lab5.repository.specification.BidReactivation;
import by.khaltura.lab5.repository.specification.BidStatusChange;
import by.khaltura.lab5.repository.specification.BidsByExecutor;
import by.khaltura.lab5.repository.specification.BidsByTask;
import by.khaltura.lab5.repository.specification.EntityById;

// Правила работы с откликами: подача, отзыв, выбор исполнителя
public class BidService {

    private final BidRepository bidRepository = new BidRepository();
    private final TaskService taskService = new TaskService();

    public List<Bid> byTask(int taskId) throws ServiceException {
        try {
            return bidRepository.query(SQLHelper.SQL_GET_BIDS_BY_TASK, new BidsByTask(taskId));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки откликов", e);
        }
    }

    public List<Bid> byExecutor(User executor) throws ServiceException {
        try {
            return bidRepository.query(SQLHelper.SQL_GET_BIDS_BY_EXECUTOR, new BidsByExecutor(executor.getId()));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки откликов", e);
        }
    }

    public Optional<Bid> own(int taskId, User executor) throws ServiceException {
        try {
            return bidRepository.queryForSingleResult(SQLHelper.SQL_GET_BID_BY_TASK_AND_EXECUTOR,
                    new BidByTaskAndExecutor(taskId, executor.getId()));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки отклика", e);
        }
    }

    private Bid findById(int bidId) throws ServiceException, IncorrectDataException {
        try {
            return bidRepository.queryForSingleResult(SQLHelper.SQL_GET_BID_BY_ID, new EntityById(bidId))
                    .orElseThrow(() -> new IncorrectDataException("Отклик не найден"));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка загрузки отклика", e);
        }
    }

    // Откликнуться можно на чужую опубликованную задачу и только один раз;
    // ранее отозванный отклик подаётся заново с новыми условиями
    public void submit(int taskId, User executor, BigDecimal price, LocalDate deadline, String text)
            throws ServiceException, IncorrectDataException {
        Task task = taskService.findById(taskId);
        if (task.getCustomerId() == executor.getId()) {
            throw new IncorrectDataException("Нельзя откликнуться на собственную задачу");
        }
        if (task.getStatus() != TaskStatus.PUBLISHED) {
            throw new IncorrectDataException("Задача не принимает отклики");
        }
        Optional<Bid> existing = own(taskId, executor);
        if (existing.isPresent() && existing.get().getStatus() != BidStatus.CANCELLED) {
            throw new IncorrectDataException("Вы уже откликнулись на эту задачу");
        }
        try {
            if (existing.isPresent()) {
                bidRepository.update(SQLHelper.SQL_REACTIVATE_BID,
                        new BidReactivation(price, deadline, text, existing.get().getId()));
            } else {
                bidRepository.save(new Bid(taskId, executor.getId(), price, deadline, text));
            }
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка сохранения отклика", e);
        }
    }

    // Отозвать можно только свой отклик, по которому ещё нет решения
    public void cancel(int bidId, User executor) throws ServiceException, IncorrectDataException {
        Bid bid = findById(bidId);
        if (bid.getExecutorId() != executor.getId()) {
            throw new IncorrectDataException("Отклик не найден");
        }
        if (bid.getStatus() != BidStatus.PENDING) {
            throw new IncorrectDataException("Отозвать можно только отклик, ожидающий решения");
        }
        try {
            bidRepository.update(SQLHelper.SQL_UPDATE_BID_STATUS, new BidStatusChange(BidStatus.CANCELLED, bidId));
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка отзыва отклика", e);
        }
    }

    // Заказчик выбирает исполнителя по своей опубликованной задаче; возвращает id задачи
    public int select(int bidId, User customer) throws ServiceException, IncorrectDataException {
        Bid bid = findById(bidId);
        Task task = taskService.findById(bid.getTaskId());
        if (task.getCustomerId() != customer.getId()) {
            throw new IncorrectDataException("Выбрать исполнителя может только автор задачи");
        }
        if (bid.getStatus() != BidStatus.PENDING) {
            throw new IncorrectDataException("Этот отклик уже неактуален");
        }
        TaskService.checkTransition(task, TaskStatus.IN_PROGRESS);
        try {
            if (!bidRepository.acceptBid(bidId, task.getId())) {
                throw new IncorrectDataException("Исполнитель по задаче уже выбран");
            }
            return task.getId();
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка выбора исполнителя", e);
        }
    }
}
