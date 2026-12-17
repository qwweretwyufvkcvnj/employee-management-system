package com.manireddy.employees;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record EmployeeRequest(
    @NotBlank @Size(max=100) String name,
    @NotBlank @Email @Size(max=254) String email,
    @NotBlank @Size(max=80) String department,
    @NotBlank @Size(max=100) String jobTitle,
    @NotNull @PastOrPresent LocalDate hireDate,
    @NotNull Employee.Status status
) {}
