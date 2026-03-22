package com.singhfyu.banking.service.impl;

import com.singhfyu.banking.dto.response.PageResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.entity.Transaction;
import com.singhfyu.banking.mapper.TransactionMapper;
import com.singhfyu.banking.repository.AccountRepository;
import com.singhfyu.banking.repository.TransactionRepository;
import com.singhfyu.banking.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
/*
    @Override
    public List<TransactionResponse> getTransactions(Long accountId) {
        List<Transaction> transactionList = transactionRepository.findByAccount_Id(accountId);
        List<TransactionResponse> transactionResponseList = transactionList.stream()
                .map(transaction -> TransactionMapper.mapToTransactionResponse(transaction))
                .toList();

         return transactionResponseList;
    }

 */
    @Override
    public PageResponse<TransactionResponse> getTransactions(Long accountId, Pageable pageable) {
        Page<Transaction> transactions = transactionRepository.findByAccount_id(accountId, pageable);
        Page<TransactionResponse> mappedPage= transactions.map(transaction -> TransactionMapper.mapToTransactionResponse(transaction));
        return new PageResponse<>(mappedPage.getContent(),mappedPage.getNumber(),mappedPage.getSize(),
                mappedPage.getNumberOfElements(),
                mappedPage.getTotalPages(), mappedPage.isLast(),
                mappedPage.hasNext(), mappedPage.hasPrevious());
    }
}

