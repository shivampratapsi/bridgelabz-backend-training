package com.review.enterprisetaskmanagement.entity;

import jakarta.persistence.*;

/**
 * Represents a bug/defect task.
 * Priority score = basePriority × severityMultiplier
 */
@Entity
@DiscriminatorValue("BUG")
public class BugTask extends Task {

    public enum Severity {
        LOW(0.5), MEDIUM(1.0), HIGH(2.0), CRITICAL(3.0);

        private final double multiplier;

        Severity(double multiplier) { this.multiplier = multiplier; }

        public double getMultiplier() { return multiplier; }
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "bug_severity")
    private Severity severity;

    @Column(name = "steps_to_reproduce", columnDefinition = "TEXT")
    private String stepsToReproduce;

    @Column(name = "environment")
    private String environment;

    // ─── Abstract Method Implementations ──────────────────────────────────────

    @Override
    public double calculatePriorityScore() {
        double basePriority = getPriority() != null ? getPriority().getValue() : 1;
        double multiplier = severity != null ? severity.getMultiplier() : 1.0;
        return basePriority * multiplier;
    }

    @Override
    public double estimateCompletionTime() {
        if (severity == null) return 2.0;
        return switch (severity) {
            case CRITICAL -> 8.0;
            case HIGH     -> 4.0;
            case MEDIUM   -> 2.0;
            case LOW      -> 1.0;
        };
    }

    // ─── Validation ──────────────────────────────────────────────────────────

    @Override
    protected void validateBeforeSave() {
        if (severity == Severity.CRITICAL
                && (stepsToReproduce == null || stepsToReproduce.isBlank())) {
            throw new IllegalStateException(
                    "Critical bugs MUST have steps to reproduce. [BugTask id=" + getId() + "]");
        }
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────

    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; }

    public String getStepsToReproduce() { return stepsToReproduce; }
    public void setStepsToReproduce(String stepsToReproduce) { this.stepsToReproduce = stepsToReproduce; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }

    @Override
    public String toString() {
        return "BugTask{" + super.toString() + ", severity=" + severity + "}";
    }
}