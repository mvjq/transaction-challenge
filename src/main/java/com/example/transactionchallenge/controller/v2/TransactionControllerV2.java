package com.example.transactionchallenge.controller.v2;

import com.example.transactionchallenge.TransactionService;
import com.example.transactionchallenge.controller.dto.TransactionRequest;
import com.example.transactionchallenge.controller.dto.TransactionRequestV2;
import com.example.transactionchallenge.controller.dto.TransactionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class TransactionControllerV2 {

    private TransactionService transactionService;

    public TransactionControllerV2(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transaction")
    public ResponseEntity<TransactionResponse> createTransaction(@RequestBody TransactionRequestV2 transactionRequest) {
        var created =
                transactionService.updateTransactionBalance(transactionRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/transaction")
    public ResponseEntity<TransactionResponse> getTransactionById(@RequestParam Long transactionId) {
        return null;
    }
}


