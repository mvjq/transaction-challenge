package com.example.transactionchallenge.domain.repository.v2;
import com.example.transactionchallenge.domain.entity.v2.TransactionV2;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionV2Repository extends JpaRepository<TransactionV2,
        Long> {}
