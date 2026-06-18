package com.api.BC.Dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotNull(message = "Account number is required")
    @Positive(message = "Account number must be positive")
    private Integer accountNumber;

    // Optional initial balance, defaults to 0.0 if not provided
    private Double initialBalance;
}
