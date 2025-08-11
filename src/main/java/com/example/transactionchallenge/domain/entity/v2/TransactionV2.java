package com.example.transactionchallenge.domain.entity.v2;

import com.example.transactionchallenge.domain.OperationType;
import com.example.transactionchallenge.domain.entity.Account;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TransactionV2 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "account_id",
            referencedColumnName = "account_id",
            insertable = false,
            updatable = false
    )
    private Account account;
    @Column(name = "operation_type_id")
    private OperationType operationType;
    private double amount;
    private double balance;
    private LocalDateTime transactionDate;

    public TransactionV2() {
    }

    public TransactionV2(Account account, int operationId,
                       double amount) {
        // validation
        var operationType = OperationType.fromValue(operationId);
        if (!validAmount(amount)) {
            throw new IllegalStateException("Amount cant be zero or negative");
        }

        this.account = account;
        this.operationType = operationType;

        var curAmmount = amountWithOperationType(amount);
        this.amount = this.balance = curAmmount;

        this.transactionDate = LocalDateTime.now();
    }

    public TransactionV2(double balance) {
        this.balance = balance;
    }

    private double amountWithOperationType(double amount) {
        if (operationType.isNegativeAmount()) {
            return -1 * amount;
        }
        return amount;
    }

    private boolean validAmount(double amount) {
        return amount > 0;
    }

    public Long getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void updateBalance(Double payment) {
        // amount = balance
        // 100 = amount = balance
        // 13.5
        // 18.7
        // 67.8
        var newBalance = balance - payment;
        if (newBalance < 0) {
            throw new IllegalStateException("Balance cant be negative after " +
                                            "payment");
        }

        balance = newBalance;
    }
}
