package com.singhfyu.banking.service;

import com.singhfyu.banking.dto.response.PageResponse;
import com.singhfyu.banking.dto.response.TransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TransactionService {
   // public List<TransactionResponse> getTransactions(Long accountId) ;
   public PageResponse<TransactionResponse> getTransactions(Long accountId, Pageable pageable) ;

}
