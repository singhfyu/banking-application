package com.singhfyu.banking.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
public class AccountResponse {
    private long id;
    private String firstName;
    private String lastName;
    private BigDecimal balance;
}
