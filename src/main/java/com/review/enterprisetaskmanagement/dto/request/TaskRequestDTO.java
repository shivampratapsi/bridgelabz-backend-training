package com.review.enterprisetaskmanagement.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import org.aspectj.lang.annotation.RequiredTypes;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

public class TaskRequestDTO {
//     Title: Required, 5-200 characters
//- Priority: Required
//- Due date: Required, must be future
//- Custom validation: Critical bugs must have steps to reproduce
//- Custom validation: Feature tasks must have at least one acceptance criterion

    @NotBlank
    @Size(min = 5, max = 200)
    private String title;

    @NotBlank
    private String priority;
    @Future
    private LocalDateTime dueDate;

}
