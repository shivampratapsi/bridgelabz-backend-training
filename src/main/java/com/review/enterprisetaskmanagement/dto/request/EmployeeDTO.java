package com.review.enterprisetaskmanagement.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeDTO {

//    **EmployeeDTO Validation**:
//- EmployeeId: Must match pattern EMP-XXX
//- Email: Valid email format
//- Name: Required, 2-100 characters


    private int EmployeeId;
    @Email
    private String email;
    @NotBlank
    private String name;
}
