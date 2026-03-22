package com.singhfyu.banking.mapper;


import com.singhfyu.banking.dto.response.TransactionResponse;
import com.singhfyu.banking.entity.Transaction;

public class TransactionMapper {
    public static TransactionResponse mapToTransactionResponse(Transaction transaction){
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getCreatedAt()
        );
    }
}
