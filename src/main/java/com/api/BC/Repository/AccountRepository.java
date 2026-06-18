package com.api.BC.Repository;

import com.api.BC.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(int accountNumber);

    boolean existsByAccountNumber(int accountNumber);

    // Pessimistic lock to avoid race conditions on concurrent deposits/withdrawals
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Account> findById(Long id);
}
