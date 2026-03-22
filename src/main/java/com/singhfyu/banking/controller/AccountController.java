package com.singhfyu.banking.controller;

import com.singhfyu.banking.dto.request.AmountRequest;
import com.singhfyu.banking.dto.request.CreateAccountRequest;
import com.singhfyu.banking.dto.request.TransferRequest;
import com.singhfyu.banking.dto.response.AccountResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.dto.response.TransferResponse;
import com.singhfyu.banking.service.AccountService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody CreateAccountRequest createAccountRequest){
        AccountResponse accountResponse = accountService.createAccount(createAccountRequest);
        return new ResponseEntity<>(accountResponse, HttpStatus.CREATED);
    }
    @GetMapping("/accounts/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable("id") long id){
        AccountResponse accountResponse= accountService.getAccount(id);
        return ResponseEntity.ok(accountResponse);
    }
    @PostMapping("/accounts/{id}/deposit")
    public ResponseEntity<AccountResponse> deposit(@PathVariable long id, @RequestBody @Valid AmountRequest amountRequest){
        AccountResponse accountResponse = accountService.deposit(id, amountRequest.getAmount());
        return ResponseEntity.ok(accountResponse);
    }
    @PostMapping("/accounts/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdraw(@PathVariable long id, @RequestBody @Valid AmountRequest amountRequest){
        AccountResponse accountResponse = accountService.withdraw(id, amountRequest.getAmount());
        return ResponseEntity.ok(accountResponse);
    }
    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(@RequestBody @Valid TransferRequest transferRequest){
        return ResponseEntity.ok(accountService.transfer(transferRequest));
    }

}
