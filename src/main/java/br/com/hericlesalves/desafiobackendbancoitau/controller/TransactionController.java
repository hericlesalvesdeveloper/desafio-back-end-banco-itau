package br.com.hericlesalves.desafiobackendbancoitau.controller;

import br.com.hericlesalves.desafiobackendbancoitau.dto.TransactionRequest;
import br.com.hericlesalves.desafiobackendbancoitau.model.Transaction;
import br.com.hericlesalves.desafiobackendbancoitau.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.OffsetDateTime;

@RestController
@RequestMapping("/transacao")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Void> createTransaction(@Valid @RequestBody TransactionRequest transactionRequest) {
        if(transactionRequest.getDataHora().isAfter(OffsetDateTime.now()) || transactionRequest.getValor() <= 0) {
           return ResponseEntity.unprocessableContent().build();
        }

        transactionService.addTransaction(new Transaction(transactionRequest.getValor(), transactionRequest.getDataHora()));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearTransactions() {
        transactionService.clearTransaction();
        return ResponseEntity.ok().build();
    }

}
