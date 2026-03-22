package com.singhfyu.banking.mapper;

import com.singhfyu.banking.dto.request.CreateAccountRequest;
import com.singhfyu.banking.dto.response.AccountResponse;
import com.singhfyu.banking.entity.Account;

public class AccountMapper {

    public static AccountResponse maptoAccountResponse(Account account){
        return new AccountResponse(
            account.getId(),
            account.getFirstName(),
            account.getLastName(),
            account.getBalance() );
    }

    public static Account maptoAccount(CreateAccountRequest createAccountRequest){
        return new Account(
                createAccountRequest.getFirstName(),
                createAccountRequest.getLastName(),
                createAccountRequest.getBalance() );
    }
}
