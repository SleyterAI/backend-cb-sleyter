package com.api.BC.Service;




import com.api.BC.Exception.AccountNotFoundException;
import com.api.BC.Model.Account;
import com.api.BC.Model.Transaction;
import com.api.BC.Exception.DuplicateAccountNumberException;
import com.api.BC.Exception.InsufficientFundsException;

import com.api.BC.Model.TransactionType;
import com.api.BC.Repository.AccountRepository;
import com.api.BC.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    /**
     * Creates a new account. Balance defaults to 0.0 unless an initial balance is provided.
     */
    @Transactional
    public Account createAccount(int accountNumber, Double initialBalance) {
        if (accountRepository.existsByAccountNumber(accountNumber)) {
            throw new DuplicateAccountNumberException(accountNumber);
        }

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .balance(initialBalance != null ? initialBalance : 0.0)
                .build();

        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    /**
     * Deposits money into the account and records the transaction.
     */
    @Transactional
    public Account deposit(Long accountId, Double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        recordTransaction(account, TransactionType.DEPOSIT, amount);

        return account;
    }

    /**
     * Withdraws money from the account (if funds are sufficient) and records the transaction.
     */
    @Transactional
    public Account withdraw(Long accountId, Double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        if (account.getBalance() < amount) {
            throw new InsufficientFundsException(account.getBalance(), amount);
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        recordTransaction(account, TransactionType.WITHDRAW, amount);

        return account;
    }

    @Transactional(readOnly = true)
    public List<Transaction> getTransactionsForAccount(Long accountId) {
        // Validate the account exists first, for a clean 404 instead of an empty list
        if (!accountRepository.existsById(accountId)) {
            throw new AccountNotFoundException(accountId);
        }
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId);
    }

    private void recordTransaction(Account account, TransactionType type, Double amount) {
        Transaction transaction = Transaction.builder()
                .type(type)
                .amount(amount)
                .createdAt(LocalDateTime.now())
                .account(account)
                .build();

        transactionRepository.save(transaction);
    }
}
