package com.singhfyu.banking.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class TransferResponse {
    private String referenceId;
    private long senderId;
    private long receiverId;
    public BigDecimal amount;
}
