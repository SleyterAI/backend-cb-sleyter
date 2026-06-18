package com.api.BC.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountRequest {
    @NotBlank(message="cant be blank")
    private int accountNumber;

    @NotBlank(message = "cant be blank")
    private Double initialBalance;
}
