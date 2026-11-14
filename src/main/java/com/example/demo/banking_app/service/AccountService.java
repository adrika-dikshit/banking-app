package com.example.demo.banking_app.service;

import com.example.demo.banking_app.dto.AccountDto;

import java.util.List;


//the return type and the value getting passed should be a dto
// the interface and the implementation has been separated to enable loose coupling
//if today the account service impl is based on MySQL tomo it could be based on cloud, the controller code remains the same that doesnt change
//sometmes different implemenataions are needed
//interface- this file only defines only a set of method signature and not their implementation

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto deposit(Long id, double amount);
    List<AccountDto> getAllAccount(); // returns multiple accounts
    void deleteAccount (Long id);
}


//likely business logic
//fetch acciount, aded amount,  save updated account, return updated DTO

//likely internal flow
// implwemnttion may query all rows, map entities to DTO list, return list