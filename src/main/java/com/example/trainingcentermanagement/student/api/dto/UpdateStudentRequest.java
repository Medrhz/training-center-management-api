package com.example.trainingcentermanagement.student.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateStudentRequest(@NotBlank(message = "Full name is required") String fullName,

                                   @NotBlank(message = "Email is required") @Email(message = "Invalid email format") String email,

                                   String phones) {
}
