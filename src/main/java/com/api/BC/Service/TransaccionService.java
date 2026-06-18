package com.api.BC.Service;

import com.api.BC.Dto.TransactionRequest;
import com.api.BC.Dto.TransactionResponse;
import com.api.BC.Model.Transaction;

import java.util.List;

public interface TransaccionService {
    List<TransactionResponse> getAllTransactions();

    TransactionResponse createTransaction(TransactionRequest request);
    TransactionResponse deposit(Long id, TransactionRequest request);

    TransactionResponse withdrawal(Long id, TransactionRequest request);
}
