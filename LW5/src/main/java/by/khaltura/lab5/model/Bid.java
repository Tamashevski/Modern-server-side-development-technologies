package by.khaltura.lab5.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Bid implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private int id;
    private int taskId;
    private String taskTitle;
    private int executorId;
    private String executorName;
    private String executorPhone;
    private BigDecimal price;
    private LocalDate deadline;
    private String text;
    private BidStatus status;

    public Bid() {
    }

    public Bid(int taskId, int executorId, BigDecimal price, LocalDate deadline, String text) {
        this.taskId = taskId;
        this.executorId = executorId;
        this.price = price;
        this.deadline = deadline;
        this.text = text;
        this.status = BidStatus.PENDING;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { this.taskId = taskId; }
    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }
    public int getExecutorId() { return executorId; }
    public void setExecutorId(int executorId) { this.executorId = executorId; }
    public String getExecutorName() { return executorName; }
    public void setExecutorName(String executorName) { this.executorName = executorName; }
    public String getExecutorPhone() { return executorPhone; }
    public void setExecutorPhone(String executorPhone) { this.executorPhone = executorPhone; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public BidStatus getStatus() { return status; }
    public void setStatus(BidStatus status) { this.status = status; }

    public String getDeadlineText() { return deadline == null ? "" : deadline.format(DATE); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bid other)) return false;
        return id == other.id && taskId == other.taskId && executorId == other.executorId && status == other.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, taskId, executorId, status);
    }

    @Override
    public String toString() {
        return "Bid{id=" + id + ", taskId=" + taskId + ", executorId=" + executorId + ", price=" + price
                + ", status=" + status + "}";
    }
}
