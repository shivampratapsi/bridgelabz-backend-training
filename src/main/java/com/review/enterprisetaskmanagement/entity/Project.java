package com.review.enterprisetaskmanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "projects")
public class Project {

    public enum ProjectStatus {
        PLANNING, ACTIVE, ON_HOLD, COMPLETED, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.PLANNING;

    @ManyToMany
    @JoinTable(
            name = "project_team_members",
            joinColumns = @JoinColumn(name = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "employee_id")
    )
    private Set<Employee> teamMembers = new HashSet<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Task> tasks;


    public double calculateProgress() {
        if (tasks == null || tasks.isEmpty()) return 0.0;
        long completed = tasks.stream()
                .filter(t -> t.getStatus() == Task.TaskStatus.COMPLETED)
                .count();
        return (completed * 100.0) / tasks.size();
    }

    /**
     * Sum of all task estimated hours.
     */
    public double getTotalEstimatedHours() {
        if (tasks == null) return 0.0;
        return tasks.stream()
                .mapToDouble(Task::estimateCompletionTime)
                .sum();
    }


    public boolean isActive() {
        if (status != ProjectStatus.ACTIVE) return false;
        LocalDate today = LocalDate.now();
        boolean afterStart = startDate == null || !today.isBefore(startDate);
        boolean beforeEnd  = endDate == null   || !today.isAfter(endDate);
        return afterStart && beforeEnd;
    }


    @Override
    public String toString() {
        return String.format("Project{id=%d, name='%s', status=%s, progress=%.1f%% }",
                id, name, status, calculateProgress());
    }


}
