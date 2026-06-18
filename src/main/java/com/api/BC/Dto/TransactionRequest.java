package com.api.BC.Dto;

import com.api.BC.Model.Account;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionRequest {

    @NotBlank(message = "type can't be blank")
    private String type;

    @NotBlank(message = "Amount can't be blank")
    private Double amount;

    private LocalDate createdAt;

    private Account accountId;
}









