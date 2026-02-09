package com.example.carwash.dto;

import com.example.carwash.model.SubscriptionType;
import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private Long id;

    @NotBlank(message = "Name required")
    private String name;

    @NotBlank(message = "Phone required")
    private String phone;

    @NotBlank(message = "Email required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Address required")
    private String address;

    @NotBlank(message = "Pincode required")
    private String pincode;

    @NotNull(message = "Subscription type required")
    private SubscriptionType subscriptionType;
}
