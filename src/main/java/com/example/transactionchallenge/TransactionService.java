package com.example.transactionchallenge;


import com.example.transactionchallenge.controller.dto.*;

public interface TransactionService {
    AccountResponse createAccount(AccountRequest accountRequest);
    AccountResponse getAccount(Long id);
    TransactionResponse createTransaction(TransactionRequest transactionRequest);
    TransactionResponse updateTransactionBalance(TransactionRequestV2 transactionRequest);
}
