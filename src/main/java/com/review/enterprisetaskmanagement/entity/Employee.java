package com.review.enterprisetaskmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.*;


@Setter
@Getter
@Entity
@Table(name = "employees")
public class Employee implements Comparable<Employee> {

    public enum Role { DEVELOPER, QA_ENGINEER
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Pattern(regexp = "EMP-\\d{3}", message = "emp id must match a pattern")
    @Column(name = "employee_id", unique = true, nullable = false)
    private String employeeId;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Email(message = "Must be valid email address")
    @NotBlank
    @Column(unique = true, nullable = false)
    private String email;

    @Column
    private String department;

    @Enumerated(EnumType.STRING)
    @Column
    private Role role;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "employee_skills",joinColumns = @JoinColumn(name = "employee_id"))
    @Column(name = "skill")
    private Set<String> skills = new HashSet<>();

    @OneToMany(mappedBy = "assignedEmployee", fetch = FetchType.LAZY)
    private List<Task> assignedTasks = new ArrayList<>();

    @ManyToMany(mappedBy = "teamMembers")
    private Set<Project> projects = new HashSet<>();


    @Override
    public int compareTo(Employee other) {
        if (other == null) return -1;
        return this.name.compareToIgnoreCase(other.name);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }


    @Override
    public String toString() {
        return String.format("Employee{id=%d, employeeId='%s', name='%s', department='%s', role=%s}",
                id, employeeId, name, department, role);
    }

}
