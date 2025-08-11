package com.example.transactionchallenge;

import com.example.transactionchallenge.controller.dto.*;
import com.example.transactionchallenge.domain.DomainConverter;
import com.example.transactionchallenge.domain.repository.AccountRepository;
import com.example.transactionchallenge.domain.repository.TransactionRepository;
import com.example.transactionchallenge.domain.repository.v2.TransactionV2Repository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionV2Repository repositoryV2;
    private final AccountRepository accountRepository;
    private final DomainConverter converter;
    private final TransactionV2Repository transactionV2Repository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, TransactionV2Repository repositoryV2, AccountRepository accountRepository, DomainConverter converter, TransactionV2Repository transactionV2Repository) {
        this.transactionRepository = transactionRepository;
        this.repositoryV2 = repositoryV2;
        this.accountRepository = accountRepository;
        this.converter = converter;
        this.transactionV2Repository = transactionV2Repository;
    }

    @Override
    public AccountResponse getAccount(Long id) {
        var account = accountRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return converter.toResponse(account);
    }

    @Override
    public AccountResponse createAccount(AccountRequest accountRequest) {

        if (accountRequest.documentNumber() == null ||
            accountRequest.documentNumber().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Document number is required and cannot be empty");
        }

        var account = converter.toEntity(accountRequest);
        var saved =
                accountRepository.findByDocumentNumber(account.getDocumentNumber())
                .orElse(accountRepository.save(account));
        return converter.toResponse(saved);
    }

    @Override
    public TransactionResponse createTransaction(TransactionRequest transactionRequest) {

        if (transactionRequest.accountId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account ID is required and cannot be empty");
        }

        var account =
                accountRepository.findById(transactionRequest.accountId())
                        .orElseThrow(() ->
                                new  ResponseStatusException(HttpStatus.NOT_FOUND));
        var transaction = converter.toEntity(transactionRequest, account);
        var saved = transactionRepository.save(transaction);

        return converter.toResponse(saved);
    }

    @Override
    public TransactionResponse updateTransactionBalance(TransactionRequestV2 transactionRequest) {

        var transaction =
                transactionV2Repository.findById(transactionRequest.transactionId())
                        .orElseThrow(() -> new   ResponseStatusException(HttpStatus.NOT_FOUND));

        transaction.updateBalance(transactionRequest.payment());
        transactionV2Repository.save(transaction);

        //TODO convert to Dto
        converter.toResponseV2(transaction);
        return null;
    }
}
