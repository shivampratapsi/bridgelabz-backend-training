package com.review.enterprisetaskmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Getter
@Entity
@Table(name = "tasks")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "task_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Task {

    public enum TaskStatus {
        TODO, IN_PROGRESS, IN_REVIEW, COMPLETED, CANCELLED
    }

    public enum TaskPriority {
        LOW(1), MEDIUM(2), HIGH(3), CRITICAL(4);

        private final int value;

        TaskPriority(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.TODO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee assignedEmployee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Version
    private Long version;

    @Column(nullable = false)
    private LocalDate dueDate;


    public abstract double calculatePriorityScore();

    public abstract double estimateCompletionTime();


    public boolean isOverdue() {
        if (dueDate == null) return false;
        return LocalDate.now().isAfter(dueDate)
                && status != TaskStatus.COMPLETED
                && status != TaskStatus.CANCELLED;
    }


    public long getDaysRemaining() {
        if (dueDate == null) return Long.MAX_VALUE;
        return ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    }


    @PrePersist
    protected void onPrePersist() {
        if (status == null) status = TaskStatus.TODO;
        validateBeforeSave();
    }

    @PreUpdate
    protected void onPreUpdate() {
        validateBeforeSave();
    }


    protected void validateBeforeSave() {

    }


    @Override
    public String toString() {
        return String.format("Task{id=%d, title='%s', priority=%s, status=%s, dueDate=%s, overdue=%s}",
                id, title, priority, status, dueDate, isOverdue());
    }



}