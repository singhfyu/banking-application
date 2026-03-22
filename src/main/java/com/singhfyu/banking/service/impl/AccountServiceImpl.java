package com.singhfyu.banking.service.impl;

import com.singhfyu.banking.dto.request.CreateAccountRequest;
import com.singhfyu.banking.dto.request.TransferRequest;
import com.singhfyu.banking.dto.response.AccountResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.dto.response.TransferResponse;
import com.singhfyu.banking.entity.Account;
import com.singhfyu.banking.entity.Transaction;
import com.singhfyu.banking.entity.TransactionType;
import com.singhfyu.banking.exception.InsufficientBalanceException;
import com.singhfyu.banking.exception.ResourceNotFoundException;
import com.singhfyu.banking.mapper.AccountMapper;
import com.singhfyu.banking.repository.AccountRepository;
import com.singhfyu.banking.repository.TransactionRepository;
import com.singhfyu.banking.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;


    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        Account createdAccount = accountRepository.save(AccountMapper.maptoAccount((createAccountRequest)));
        return AccountMapper.maptoAccountResponse(createdAccount);
    }

    @Override
    public AccountResponse getAccount(long id) {
        Account account= accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid ID"));
        return AccountMapper.maptoAccountResponse(account);
    }

    @Override
    public AccountResponse deposit(long id,BigDecimal amount) {
        log.info("Deposit of amount {} started from account id-{} ", amount,id);
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount must be non-negative");
        }
        Account account= accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid ID"));
        account.setBalance(account.getBalance().add(amount));
        Account updatedAccount = accountRepository.save(account);

        Transaction txn = new Transaction();
        txn.setAccount(account);
        txn.setType(TransactionType.DEPOSIT);
        txn.setAmount(amount);
        txn.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(txn);

        return AccountMapper.maptoAccountResponse(updatedAccount);
    }

    @Override
    public AccountResponse withdraw(long id, BigDecimal amount) {
        log.info("Withdrawal of amount {} started from account id-{} ", amount,id);

        Account account= accountRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid ID"));
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount must be non-negative");
        }
        if(amount.compareTo(account.getBalance())>0){
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        account.setBalance(account.getBalance().subtract(amount));
        Account updatedAccount= accountRepository.save(account);

        Transaction txn = new Transaction();
        txn.setAccount(account);
        txn.setType(TransactionType.WITHDRAW);
        txn.setAmount(amount);
        txn.setCreatedAt(LocalDateTime.now());

        transactionRepository.save(txn);

        return AccountMapper.maptoAccountResponse(updatedAccount);
    }

    @Override
    @Transactional
    public TransferResponse transfer(TransferRequest transferRequest) {
        log.info("Transfer of amount {} started from account id-{} to account id-{}", transferRequest.getAmount(), transferRequest.getSenderId(), transferRequest.getReceiverId());
        BigDecimal transferAmount = transferRequest.getAmount();
        Account senderAccount = accountRepository.findById(transferRequest.getSenderId())
                .orElseThrow(()->new ResourceNotFoundException("Sender's account does not exist!"));
        Account receiverAccount = accountRepository.findById(transferRequest.getReceiverId())
                .orElseThrow(()->new ResourceNotFoundException("Receiver's account does not exist!"));
        if(senderAccount.getId().equals(receiverAccount.getId())){
            throw new IllegalArgumentException("Sender and receiver can't be same!");
        }
        if(transferAmount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Transfer amount must be positive!");
        }

        if(senderAccount.getBalance().compareTo(transferAmount) < 0){
            throw new InsufficientBalanceException("Insufficient balance in sender's account!");
        }
        //update balance of both accounts
        senderAccount.setBalance(senderAccount.getBalance().subtract(transferAmount));
        receiverAccount.setBalance(receiverAccount.getBalance().add(transferAmount));

        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);

        //Transaction update
        String refId = UUID.randomUUID().toString();

        Transaction txn1 = new Transaction();
        //senders transaction
        txn1.setAccount(senderAccount);
        txn1.setType(TransactionType.WITHDRAW);
        txn1.setAmount(transferAmount);
        txn1.setCreatedAt(LocalDateTime.now());
        txn1.setReferenceId(refId);

        transactionRepository.save(txn1);

        Transaction txn2 = new Transaction();
        //senders transaction
        txn2.setAccount(receiverAccount);
        txn2.setType(TransactionType.DEPOSIT);
        txn2.setAmount(transferAmount);
        txn2.setCreatedAt(LocalDateTime.now());
        txn2.setReferenceId(refId);

        transactionRepository.save(txn2);

        return new TransferResponse(
                refId,
                senderAccount.getId(),
                receiverAccount.getId(),
                transferAmount
        );
    }


}