package com.example.carwash.dto;

import com.example.carwash.model.SubscriptionType;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDTO {

    private Long id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String pincode;

    private SubscriptionType subscriptionType;
    private Double subscriptionFee;
}
