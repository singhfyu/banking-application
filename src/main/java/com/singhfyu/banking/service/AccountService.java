package com.singhfyu.banking.service;

import com.singhfyu.banking.dto.request.CreateAccountRequest;
import com.singhfyu.banking.dto.request.TransferRequest;
import com.singhfyu.banking.dto.response.AccountResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.dto.response.TransferResponse;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest);
    public AccountResponse getAccount(long id);
    public AccountResponse deposit(long id,BigDecimal amount);
    public AccountResponse withdraw(long id, BigDecimal amount);
    public TransferResponse transfer(TransferRequest transferRequest);
}
