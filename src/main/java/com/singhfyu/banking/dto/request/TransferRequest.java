package com.singhfyu.banking.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class TransferRequest {
    private long senderId;
    private long receiverId;
    @Positive(message="Transfer amount must be positive!")
    public BigDecimal amount;
}

