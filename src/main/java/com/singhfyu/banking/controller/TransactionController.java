package com.singhfyu.banking.controller;

import com.singhfyu.banking.dto.response.PageResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.service.TransactionService;
import jakarta.validation.constraints.Max;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts/{accountId}")
public class TransactionController {
    private final TransactionService transactionService;
/*
    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionResponse>> getTransactions(@PathVariable("accountId") Long accountId){
        List<TransactionResponse> transactionResponses = transactionService.getTransactions(accountId);
        return ResponseEntity.ok(transactionResponses);
    }
*/
@GetMapping("/transactions")
public ResponseEntity<PageResponse<TransactionResponse>> getTransactions(@PathVariable("accountId") Long accountId,
                                                                         @RequestParam(defaultValue = "0") int pageNumber,
                                                                         @RequestParam(defaultValue = "5") int pageSize){
    if(pageSize>50) throw new IllegalArgumentException("Page size must not exceed 50");
    Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("createdAt").descending());
    PageResponse<TransactionResponse> transactionResponses = transactionService.getTransactions(accountId,pageable);
    return ResponseEntity.ok(transactionResponses);
                                                                 }
}
