package by.khaltura.lab5.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Task implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private int id;
    private int customerId;
    private String customerName;
    private int categoryId;
    private String categoryName;
    private String title;
    private String description;
    private BigDecimal budget;
    private LocalDate deadline;
    private String location;
    private TaskStatus status;
    private String moderationComment;
    private LocalDateTime createdAt;
    private int bidsCount;

    public Task() {
    }

    public Task(int customerId, int categoryId, String title, String description,
                BigDecimal budget, LocalDate deadline, String location) {
        this.customerId = customerId;
        this.categoryId = categoryId;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.location = location;
        this.status = TaskStatus.PENDING_MODERATION;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getBudget() { return budget; }
    public void setBudget(BigDecimal budget) { this.budget = budget; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public String getModerationComment() { return moderationComment; }
    public void setModerationComment(String moderationComment) { this.moderationComment = moderationComment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public int getBidsCount() { return bidsCount; }
    public void setBidsCount(int bidsCount) { this.bidsCount = bidsCount; }

    // Даты в привычном формате для JSP: ${task.deadlineText}
    public String getDeadlineText() { return deadline == null ? "" : deadline.format(DATE); }
    public String getCreatedAtText() { return createdAt == null ? "" : createdAt.format(DATE_TIME); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task other)) return false;
        return id == other.id && customerId == other.customerId && categoryId == other.categoryId
                && Objects.equals(title, other.title) && status == other.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerId, categoryId, title, status);
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', budget=" + budget + ", status=" + status + "}";
    }
}
