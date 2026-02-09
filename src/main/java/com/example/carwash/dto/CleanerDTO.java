package com.example.carwash.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CleanerDTO {

    private Long id;

    @NotBlank(message = "Name required")
    private String name;

    @NotBlank(message = "Phone required")
    private String phone;

    @NotBlank(message = "Email required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Pincode required")
    private String pincode;

    @NotNull(message = "Salary required")
    @Positive(message = "Salary must be positive")
    private Double salary;

    private Boolean available = true;
}
