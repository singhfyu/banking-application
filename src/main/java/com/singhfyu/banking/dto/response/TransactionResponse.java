package com.singhfyu.banking.dto.response;

import com.singhfyu.banking.entity.Account;
import com.singhfyu.banking.entity.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class TransactionResponse{

    private long id;
    private long accountId;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime createdAt;
}
